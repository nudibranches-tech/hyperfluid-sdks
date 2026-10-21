// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The org storage harbors API, from
/// [`OrgStorage::harbors`](crate::api::OrgStorage::harbors).
#[derive(Clone)]
pub struct OrgStorageHarbors {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for OrgStorageHarbors {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("OrgStorageHarbors")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl OrgStorageHarbors {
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

    /// The zones API, with the options of this one.
    #[must_use]
    pub fn zones(&self) -> super::OrgStorageHarborsZones {
        super::OrgStorageHarborsZones::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// `GET /api/v1/organizations/{organization_id}/storage/harbors`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::HarborStorageBindingView>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/storage/harbors",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `PATCH /api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn update(
        &self,
        organization_id: uuid::Uuid,
        harbor_slug: &str,
        patch_harbor_storage_binding_request: crate::models::PatchHarborStorageBindingRequest,
    ) -> crate::api::Call<crate::models::HarborStorageBindingView> {
        crate::request::Request::new(
            http::Method::PATCH,
            "/api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_path_param("harbor_slug", harbor_slug)
        .with_body_param(patch_harbor_storage_binding_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
