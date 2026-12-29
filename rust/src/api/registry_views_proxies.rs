// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The registry views proxies API, from
/// [`RegistryViews::proxies`](crate::api::RegistryViews::proxies).
#[derive(Clone)]
pub struct RegistryViewsProxies {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for RegistryViewsProxies {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("RegistryViewsProxies")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl RegistryViewsProxies {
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

    /// List the harbor's registry proxies with their state. Requires `registry:read`
    /// on the harbor.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/proxies`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::RegistryProxiesResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/proxies",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Declare a registry proxy. Requires `registry:manage` on the environment.
    ///
    /// Returns as soon as the proxy is declared; it is set up in the background.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/proxies`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 500).
    pub fn create(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        create_registry_proxy_request_body: crate::models::CreateRegistryProxyRequestBody,
    ) -> crate::api::Call<crate::models::RegistryProxyResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/proxies",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_body_param(create_registry_proxy_request_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Remove a registry proxy. What it cached is no longer reachable; its
    /// traceability record stays until the registry is deleted. Requires
    /// `registry:manage` on the environment.
    ///
    /// `DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/proxies/{upstream}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn delete(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        upstream: &str,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::DELETE, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/proxies/{upstream}")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_path_param("upstream", upstream)
            .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// Edit a registry proxy: replaces the egress lists attached to it. Requires the editor role.
    ///
    /// `PATCH /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/proxies/{upstream}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 500).
    pub fn update(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        upstream: &str,
        patch_registry_proxy_request_body: crate::models::PatchRegistryProxyRequestBody,
    ) -> crate::api::Call<crate::models::RegistryProxyResponse> {
        crate::request::Request::new(http::Method::PATCH, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/proxies/{upstream}")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_path_param("upstream", upstream)
            .with_body_param(patch_registry_proxy_request_body)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// The images a proxy cached, most recently synced first, with their upstream
    /// reference, digest, sync times and scan state. Requires `registry:read` on the
    /// harbor.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/proxies/{upstream}/images`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn list_images(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        upstream: &str,
    ) -> crate::api::Call<crate::models::RegistryProxyImagesResponse> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/proxies/{upstream}/images")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_path_param("upstream", upstream)
            .with_options(&self.options)
        .json(&self.cfg)
    }
}
