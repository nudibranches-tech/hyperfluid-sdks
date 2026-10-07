// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]
#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The hf key value caches API, from the client's
/// [`hf_key_value_caches`](crate::api::Hyperfluid::hf_key_value_caches).
#[derive(Clone)]
pub struct HfKeyValueCaches {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for HfKeyValueCaches {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("HfKeyValueCaches")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl HfKeyValueCaches {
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

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-key-value-caches`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::HfKeyValueCacheResponse>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-key-value-caches",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-key-value-caches/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 500).
    pub fn create_hf_key_value_cache_crd(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        create_hf_key_value_cache_crd_request_body: crate::models::CreateHfKeyValueCacheCrdRequestBody,
    ) -> crate::api::Call<crate::models::HfKeyValueCacheResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-key-value-caches/crd",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_body_param(create_hf_key_value_cache_crd_request_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        cache_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::HfKeyValueCacheResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("cache_id", &cache_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve_crd(
        &self,
        organization_id: uuid::Uuid,
        cache_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::HfKeyValueCacheCrdSpecResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}/crd",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("cache_id", &cache_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn delete_crd(
        &self,
        organization_id: uuid::Uuid,
        cache_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}/crd",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("cache_id", &cache_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `PATCH /api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 500).
    pub fn update_crd(
        &self,
        organization_id: uuid::Uuid,
        cache_id: uuid::Uuid,
        patch_hf_key_value_cache_crd_request_body: crate::models::PatchHfKeyValueCacheCrdRequestBody,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::PATCH,
            "/api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}/crd",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("cache_id", &cache_id, "simple", false)
        .with_body_param(patch_hf_key_value_cache_crd_request_body)
        .with_options(&self.options)
        .empty(&self.cfg)
    }
}
