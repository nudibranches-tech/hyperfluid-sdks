// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The org storage API, from the client's
/// [`org_storage`](crate::api::Hyperfluid::org_storage).
#[derive(Clone)]
pub struct OrgStorage {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for OrgStorage {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("OrgStorage")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl OrgStorage {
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

    /// The harbors API, with the options of this one.
    #[must_use]
    pub fn harbors(&self) -> super::OrgStorageHarbors {
        super::OrgStorageHarbors::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// `GET /api/v1/organizations/{organization_id}/storage`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve_organization_storage(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::OrgStorageView> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/storage",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `PATCH /api/v1/organizations/{organization_id}/storage`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn update_organization_storage(
        &self,
        organization_id: uuid::Uuid,
        patch_org_storage_request: crate::models::PatchOrgStorageRequest,
    ) -> crate::api::Call<crate::models::OrgStorageView> {
        crate::request::Request::new(
            http::Method::PATCH,
            "/api/v1/organizations/{organization_id}/storage",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_body_param(patch_org_storage_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/storage/zones`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_organization_storage_zones(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::StorageZoneView>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/storage/zones",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
