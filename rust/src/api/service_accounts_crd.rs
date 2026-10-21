// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The service accounts crd API, from
/// [`ServiceAccounts::crd`](crate::api::ServiceAccounts::crd).
#[derive(Clone)]
pub struct ServiceAccountsCrd {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for ServiceAccountsCrd {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("ServiceAccountsCrd")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl ServiceAccountsCrd {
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

    /// `POST /api/v1/organizations/{organization_id}/service-accounts/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 409, 500).
    pub fn create(
        &self,
        organization_id: uuid::Uuid,
        create_service_account_crd_request_body: crate::models::CreateServiceAccountCrdRequestBody,
    ) -> crate::api::Call<crate::models::ServiceAccount> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/service-accounts/crd",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_body_param(create_service_account_crd_request_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Read the Keycloak-client settings of a service account.
    ///
    /// These live on the `ServiceAccount` CRD, not in the console database: the
    /// database row holds identity and credential location, the CRD holds the
    /// desired client configuration the operator reconciles into Keycloak.
    ///
    /// `GET /api/v1/organizations/{organization_id}/service-accounts/crd/{client_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        client_id: &str,
    ) -> crate::api::Call<crate::models::ServiceAccountCrdConfig> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/service-accounts/crd/{client_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_path_param("client_id", client_id)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `PUT /api/v1/organizations/{organization_id}/service-accounts/crd/{client_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 500).
    pub fn update(
        &self,
        organization_id: uuid::Uuid,
        client_id: &str,
        update_service_account_crd_request_body: crate::models::UpdateServiceAccountCrdRequestBody,
    ) -> crate::api::Call<crate::models::ServiceAccountCrdConfig> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/organizations/{organization_id}/service-accounts/crd/{client_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_path_param("client_id", client_id)
        .with_body_param(update_service_account_crd_request_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/service-accounts/crd/{client_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn delete(&self, organization_id: uuid::Uuid, client_id: &str) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/service-accounts/crd/{client_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_path_param("client_id", client_id)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// Request a new Keycloak client secret for a service account.
    ///
    /// Records the request on the CRD and returns immediately — the operator does
    /// the rotation and republishes the credentials to the secret store. Poll the
    /// client configuration endpoint and wait for `secret_rotation_pending` to clear
    /// before downloading the new credentials.
    ///
    /// The previous secret stops working as soon as the operator applies this, so
    /// every consumer has to be handed the new one.
    ///
    /// `POST /api/v1/organizations/{organization_id}/service-accounts/crd/{client_id}/rotate-secret`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn rotate_secret(
        &self,
        organization_id: uuid::Uuid,
        client_id: &str,
    ) -> crate::api::Call<crate::models::ServiceAccountCrdConfig> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/service-accounts/crd/{client_id}/rotate-secret")

        .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_path_param("client_id", client_id)
            .with_options(&self.options)
        .json(&self.cfg)
    }
}
