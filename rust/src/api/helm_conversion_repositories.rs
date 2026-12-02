// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The helm conversion repositories API, from
/// [`HelmConversion::repositories`](crate::api::HelmConversion::repositories).
#[derive(Clone)]
pub struct HelmConversionRepositories {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for HelmConversionRepositories {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("HelmConversionRepositories")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl HelmConversionRepositories {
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

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::HelmConversionRepositoryResponse>> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 409).
    pub fn create(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        register_helm_conversion_repository_request: crate::models::RegisterHelmConversionRepositoryRequest,
    ) -> crate::api::Call<crate::models::HelmConversionRepositoryResponse> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_body_param(register_helm_conversion_repository_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories/{repository_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn delete(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        repository_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::DELETE, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories/{repository_id}")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("repository_id", repository_id, "simple", false)
            .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories/{repository_id}/pull-requests`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404).
    pub fn update_pull_requests(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        repository_id: uuid::Uuid,
        helm_conversion_pull_requests_request: crate::models::HelmConversionPullRequestsRequest,
    ) -> crate::api::Call<crate::models::HelmConversionRepositoryResponse> {
        crate::request::Request::new(http::Method::PUT, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories/{repository_id}/pull-requests")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_styled_path_param("repository_id", repository_id, "simple", false)
            .with_body_param(helm_conversion_pull_requests_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }
}
