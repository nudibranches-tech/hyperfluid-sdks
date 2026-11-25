// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The registry views API, from the client's
/// [`registry_views`](crate::api::Hyperfluid::registry_views).
#[derive(Clone)]
pub struct RegistryViews {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for RegistryViews {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("RegistryViews")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl RegistryViews {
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

    /// The projects API, with the options of this one.
    #[must_use]
    pub fn projects(&self) -> super::RegistryViewsProjects {
        super::RegistryViewsProjects::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The proxies API, with the options of this one.
    #[must_use]
    pub fn proxies(&self) -> super::RegistryViewsProxies {
        super::RegistryViewsProxies::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// List the repositories under the harbor's registry, **filtered by the caller's
    /// Hyperfluid org role**.
    ///
    /// Any org member (viewer / editor / owner) can see ALL projects in the org's
    /// registry (access is now determined solely by org role, not per-project
    /// membership). A caller with no org role sees an empty list. This mirrors how
    /// caas / dbaas / buckets are gated — a single org-level role, no per-project
    /// membership table.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/catalog`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve_organization_harbor_registry_catalog(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::CatalogResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/catalog",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Get the GC schedule and last-run status for the harbor's registry. Reads
    /// the Registry CR directly (no DB). Member role.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/gc`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve_organization_harbor_registry(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::GcStatusResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/gc",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Trigger a manual GC run on the harbor's registry. Patches the Registry CR
    /// annotation `hyperfluid.nudibranches.tech/gc-requested-at` to the current
    /// RFC3339 time; the operator reconciler creates a one-shot Job. Editor role.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/gc`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn registry_organization_harbor(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/gc",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// The usage / quota read view for the harbor's registry.
    ///
    /// Any org member (viewer / editor / owner) can see all project usage. A caller
    /// with no org role receives an empty usage response. This mirrors how caas /
    /// dbaas / buckets are gated — a single org-level role, no per-project
    /// membership table.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/usage`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve_organization_harbor_registry_usage(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::RegistryUsageResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/usage",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
