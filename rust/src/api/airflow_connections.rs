// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The airflow connections API, from the client's
/// [`airflow_connections`](crate::api::Hyperfluid::airflow_connections).
#[derive(Clone)]
pub struct AirflowConnections {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for AirflowConnections {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("AirflowConnections")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl AirflowConnections {
    pub(super) fn new(cfg: std::sync::Arc<Configuration>) -> Self {
        Self {
            cfg,
            options: crate::api::RequestOptions::default(),
        }
    }

    /// Applies `options` (headers, timeout, retries, idempotency key) to the calls made
    /// through the returned value.
    #[must_use]
    pub fn with_options(mut self, options: crate::api::RequestOptions) -> Self {
        self.options = options;
        self
    }

    /// `GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_organization_airflow_connections(
        &self,
        organization_id: uuid::Uuid,
        instance_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::AirflowConnectionResponse>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/airflows/{instance_id}/connections",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("instance_id", &instance_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn create_organization_airflow_connection(
        &self,
        organization_id: uuid::Uuid,
        instance_id: uuid::Uuid,
        create_airflow_connection_request: crate::models::CreateAirflowConnectionRequest,
    ) -> crate::api::Call<crate::models::AirflowConnectionResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/airflows/{instance_id}/connections",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("instance_id", &instance_id, "simple", false)
        .with_body_param(create_airflow_connection_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections/{connection_name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve_organization_airflow_connection(
        &self,
        organization_id: uuid::Uuid,
        instance_id: uuid::Uuid,
        connection_name: &str,
    ) -> crate::api::Call<crate::models::AirflowConnectionResponse> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/airflows/{instance_id}/connections/{connection_name}")

        .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_styled_path_param("instance_id", &instance_id, "simple", false)
            .with_path_param("connection_name", connection_name)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections/{connection_name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn delete_organization_airflow_connection(
        &self,
        organization_id: uuid::Uuid,
        instance_id: uuid::Uuid,
        connection_name: &str,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::DELETE, "/api/v1/organizations/{organization_id}/airflows/{instance_id}/connections/{connection_name}")

        .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_styled_path_param("instance_id", &instance_id, "simple", false)
            .with_path_param("connection_name", connection_name)
            .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `PATCH /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections/{connection_name}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404).
    pub fn update_organization_airflow_connection(
        &self,
        organization_id: uuid::Uuid,
        instance_id: uuid::Uuid,
        connection_name: &str,
        patch_airflow_connection_request: crate::models::PatchAirflowConnectionRequest,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::PATCH, "/api/v1/organizations/{organization_id}/airflows/{instance_id}/connections/{connection_name}")

        .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_styled_path_param("instance_id", &instance_id, "simple", false)
            .with_path_param("connection_name", connection_name)
            .with_body_param(patch_airflow_connection_request)
            .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// The environment identity asking is not the identity the session is minted
    /// for, and that separation is the whole design.
    ///
    /// A task pod authenticates as the environment's data-plane service account —
    /// the one ADR-0020 §3 makes every DAG act as, whose credentials already sit in
    /// the reserved `hyperfluid_default` row. That proves *which environment* is
    /// asking. What it gets is a session for the **connection's own** scoped
    /// identity, so the access level stays a property of the declaration (D2) and
    /// two connections on one environment still differ.
    ///
    /// Three checks, none of them redundant:
    ///
    /// 1. the caller is a service account, and it is *this* environment's
    ///    (`Airflow.status.dataPlaneIdentity`, published by the operator so the
    ///    derivation lives in one binary);
    /// 2. the declaration is bound to this environment — `scoped_connection`
    ///    compares the CR's `airflowRef.uid`, so a same-named replacement does not
    ///    inherit it;
    /// 3. the principal the declaration names is a platform identity owned by that
    ///    very declaration. Without this, a forged `status.objectStorePrincipal`
    ///    would be a request to mint a session for any subject at all; with it, a
    ///    forged value names an account whose managed owner is not this connection
    ///    and the mint never happens.
    ///
    /// `POST /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections/{connection_name}/s3-session`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn create_s3_session(
        &self,
        organization_id: uuid::Uuid,
        instance_id: uuid::Uuid,
        connection_name: &str,
    ) -> crate::api::Call<crate::models::AirflowConnectionS3Session> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/airflows/{instance_id}/connections/{connection_name}/s3-session")

        .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_styled_path_param("instance_id", &instance_id, "simple", false)
            .with_path_param("connection_name", connection_name)
            .with_options(&self.options)
        .json(&self.cfg)
    }
}
