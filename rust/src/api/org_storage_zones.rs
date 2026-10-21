// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The org storage zones API, from
/// [`OrgStorage::zones`](crate::api::OrgStorage::zones).
#[derive(Clone)]
pub struct OrgStorageZones {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for OrgStorageZones {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("OrgStorageZones")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl OrgStorageZones {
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

    /// `GET /api/v1/organizations/{organization_id}/storage/zones`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::StorageZoneView>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/storage/zones",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/storage/zones/{zone_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409).
    pub fn enable(
        &self,
        organization_id: uuid::Uuid,
        zone_id: &str,
    ) -> crate::api::Call<crate::models::OrgStorageView> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/storage/zones/{zone_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_path_param("zone_id", zone_id)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
