// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]
#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`ServiceAccounts::list`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct ServiceAccountsListOptions {
    /// The `name` query parameter.
    pub name: Option<String>,
}

impl ServiceAccountsListOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { name: None }
    }

    /// Sets the `name` query parameter.
    #[must_use]
    pub fn name(mut self, name: impl Into<String>) -> Self {
        self.name = Some(name.into());
        self
    }
}

/// The service accounts API, from the client's
/// [`service_accounts`](crate::api::Hyperfluid::service_accounts).
#[derive(Clone)]
pub struct ServiceAccounts {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for ServiceAccounts {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("ServiceAccounts")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl ServiceAccounts {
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
    pub fn create_crd(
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
    pub fn retrieve_crd(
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
    pub fn update_crd(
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
    pub fn delete_crd(&self, organization_id: uuid::Uuid, client_id: &str) -> crate::api::Call<()> {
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
    pub fn rotate_secret_crd(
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

    /// `GET /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn list_attributes(
        &self,
        organization_id: uuid::Uuid,
        service_account_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ServiceAccountAttributesResponse> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes")

        .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_styled_path_param("service_account_id", &service_account_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `PUT /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404).
    pub fn update_attributes(
        &self,
        organization_id: uuid::Uuid,
        service_account_id: uuid::Uuid,
        set_service_account_attributes_request: crate::models::SetServiceAccountAttributesRequest,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::PUT, "/api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes")

        .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_styled_path_param("service_account_id", &service_account_id, "simple", false)
            .with_body_param(set_service_account_attributes_request)
            .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn create_attribute(
        &self,
        organization_id: uuid::Uuid,
        service_account_id: uuid::Uuid,
        add_service_account_attribute_request: crate::models::AddServiceAccountAttributeRequest,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes")

        .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_styled_path_param("service_account_id", &service_account_id, "simple", false)
            .with_body_param(add_service_account_attribute_request)
            .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes/{attribute}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn delete_attribute(
        &self,
        organization_id: uuid::Uuid,
        service_account_id: uuid::Uuid,
        attribute: &str,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::DELETE, "/api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes/{attribute}")

        .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_styled_path_param("service_account_id", &service_account_id, "simple", false)
            .with_path_param("attribute", attribute)
            .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `GET /api/v1/orgs/{organization_id}/service-accounts`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<ServiceAccountsListOptions>>,
    ) -> crate::api::Call<crate::models::ListServiceAccountsResponseData> {
        let ServiceAccountsListOptions { name } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/orgs/{organization_id}/service-accounts",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_optional_query_param("name", name)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/orgs/{organization_id}/service-accounts/{service_account_id}/download`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn download(
        &self,
        organization_id: uuid::Uuid,
        service_account_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::DownloadServiceAccountResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/orgs/{organization_id}/service-accounts/{service_account_id}/download",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("service_account_id", &service_account_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
