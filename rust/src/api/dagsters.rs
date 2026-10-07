// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]
#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The dagsters API, from the client's
/// [`dagsters`](crate::api::Hyperfluid::dagsters).
#[derive(Clone)]
pub struct Dagsters {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for Dagsters {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("Dagsters")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl Dagsters {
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

    /// `GET /api/v1/organizations/{organization_id}/dagsters/{instance_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        instance_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::DagsterResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/dagsters/{instance_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("instance_id", &instance_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/dagsters/{instance_id}/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve_crd(
        &self,
        organization_id: uuid::Uuid,
        instance_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::DagsterCrdSpecResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/dagsters/{instance_id}/crd",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("instance_id", &instance_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/dagsters/{instance_id}/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn delete_crd(
        &self,
        organization_id: uuid::Uuid,
        instance_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/dagsters/{instance_id}/crd",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("instance_id", &instance_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `PATCH /api/v1/organizations/{organization_id}/dagsters/{instance_id}/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 500).
    pub fn update_crd(
        &self,
        organization_id: uuid::Uuid,
        instance_id: uuid::Uuid,
        patch_dagster_crd_request_body: crate::models::PatchDagsterCrdRequestBody,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::PATCH,
            "/api/v1/organizations/{organization_id}/dagsters/{instance_id}/crd",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("instance_id", &instance_id, "simple", false)
        .with_body_param(patch_dagster_crd_request_body)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/dagsters`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::DagsterResponse>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/dagsters",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/dagsters/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 500).
    pub fn create_crd(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        create_dagster_crd_request_body: crate::models::CreateDagsterCrdRequestBody,
    ) -> crate::api::Call<crate::models::DagsterResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/dagsters/crd",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_body_param(create_dagster_crd_request_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
