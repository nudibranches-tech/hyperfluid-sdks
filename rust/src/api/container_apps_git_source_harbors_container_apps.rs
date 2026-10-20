// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The container apps git source harbors container apps API, from
/// [`ContainerAppsGitSourceHarbors::container_apps`](crate::api::ContainerAppsGitSourceHarbors::container_apps).
#[derive(Clone)]
pub struct ContainerAppsGitSourceHarborsContainerApps {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for ContainerAppsGitSourceHarborsContainerApps {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("ContainerAppsGitSourceHarborsContainerApps")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl ContainerAppsGitSourceHarborsContainerApps {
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

    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/image-source/forgejo-credential`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn image_source_forgejo_credential(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        link_forgejo_credential_request: crate::models::LinkForgejoCredentialRequest,
    ) -> crate::api::Call<crate::models::LinkForgejoCredentialResponse> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/image-source/forgejo-credential")

        .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
            .with_body_param(link_forgejo_credential_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/image-source/preview`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 429).
    pub fn preview_image_source(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        preview_image_source_request: crate::models::PreviewImageSourceRequest,
    ) -> crate::api::Call<crate::models::PreviewImageSourceResponse> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/image-source/preview")

        .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
            .with_body_param(preview_image_source_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/image-source/test-credential`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 429).
    pub fn test_git_credential(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        test_git_credential_request: crate::models::TestGitCredentialRequest,
    ) -> crate::api::Call<crate::models::TestGitCredentialResponse> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/image-source/test-credential")

        .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
            .with_body_param(test_git_credential_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }
}
