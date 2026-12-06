// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The api keys API, from the client's
/// [`api_keys`](crate::api::Hyperfluid::api_keys).
#[derive(Clone)]
pub struct ApiKeys {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for ApiKeys {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("ApiKeys")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl ApiKeys {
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

    /// `GET /api/v1/organizations/{organization_id}/api-keys`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::ApiKeyResponse>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/api-keys",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/api-keys`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 500).
    pub fn create(
        &self,
        organization_id: uuid::Uuid,
        create_api_key_request: crate::models::CreateApiKeyRequest,
    ) -> crate::api::Call<crate::models::CreateApiKeyResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/api-keys",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_body_param(create_api_key_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/api-keys/{key_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn revoke(&self, organization_id: uuid::Uuid, key_id: uuid::Uuid) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/api-keys/{key_id}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("key_id", key_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `PUT /api/v1/organizations/{organization_id}/api-keys/{key_id}/rate-limits`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 422, 500).
    pub fn update_rate_limits(
        &self,
        organization_id: uuid::Uuid,
        key_id: uuid::Uuid,
        set_api_key_rate_limits_request: crate::models::SetApiKeyRateLimitsRequest,
    ) -> crate::api::Call<crate::models::ApiKeyResponse> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/organizations/{organization_id}/api-keys/{key_id}/rate-limits",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("key_id", key_id, "simple", false)
        .with_body_param(set_api_key_rate_limits_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
