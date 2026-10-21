// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The service accounts attributes API, from
/// [`ServiceAccounts::attributes`](crate::api::ServiceAccounts::attributes).
#[derive(Clone)]
pub struct ServiceAccountsAttributes {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for ServiceAccountsAttributes {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("ServiceAccountsAttributes")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl ServiceAccountsAttributes {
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

    /// `GET /api/v1/organizations/{organization_id}/service-accounts/{service_account_id}/attributes`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn list(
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
    pub fn update(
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
    pub fn create(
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
    pub fn delete(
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
}
