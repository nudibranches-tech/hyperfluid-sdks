// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The org storage harbors zones API, from
/// [`OrgStorageHarbors::zones`](crate::api::OrgStorageHarbors::zones).
#[derive(Clone)]
pub struct OrgStorageHarborsZones {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for OrgStorageHarborsZones {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("OrgStorageHarborsZones")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl OrgStorageHarborsZones {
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

    /// `POST /api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}/zones/{zone_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 503).
    pub fn enable_storage(
        &self,
        organization_id: uuid::Uuid,
        harbor_slug: &str,
        zone_id: &str,
    ) -> crate::api::Call<crate::models::HarborStorageBindingView> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}/zones/{zone_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_path_param("harbor_slug", harbor_slug)
        .with_path_param("zone_id", zone_id)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}/zones/{zone_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404).
    pub fn disable_storage(
        &self,
        organization_id: uuid::Uuid,
        harbor_slug: &str,
        zone_id: &str,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}/zones/{zone_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_path_param("harbor_slug", harbor_slug)
        .with_path_param("zone_id", zone_id)
        .with_options(&self.options)
        .empty(&self.cfg)
    }
}
