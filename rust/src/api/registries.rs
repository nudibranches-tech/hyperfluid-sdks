// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// The registries API, from the client's
/// [`registries`](crate::api::Hyperfluid::registries).
#[derive(Clone)]
pub struct Registries {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for Registries {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("Registries")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl Registries {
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

    /// List the harbor's registries (zero or one in v1 — one-per-harbor). Reads
    /// from the console DB; status fields (`is_ready`, `external_endpoint`) are
    /// operator-synced via the internal `update_registry_status` endpoint.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registries`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::RegistryResponse>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registries",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Create the harbor's single `Registry` CR and block on the CR↔DB bridge.
    ///
    /// Lifecycle (mirrors `container_apps/create_crd.rs`):
    /// 1. resolve the org → slug (for the CR namespace `hf-<org-slug>`),
    /// 2. resolve the harbor → slug (for the CR name `<harbor-slug>-registry`),
    /// 3. validate the harbor belongs to the org,
    /// 4. validate the harbor slug / resulting CR name fits RFC1123 63 chars,
    /// 5. if the harbor already has a registry row, return it (one-per-harbor, idempotent),
    /// 6. build the `Registry` CR spec — `registry_base_domain` is templated from
    ///    the console's configured ingress base domain (`registry_base_domain`
    ///    config, falling back to `console_base_domain`), **never hardcoded**;
    ///    `bucket_prefix` uses the CRD's `registry/` default,
    /// 7. create the CR (the console never touches K8s infra — the operator
    ///    reconciles it),
    /// 8. `wait_for_registry_id` until the reconciler stamps the DB-row id; on
    ///    timeout, DELETE the CR so we don't leave an orphan,
    /// 9. fetch the row from the DB and return it.
    ///
    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registries/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 500).
    pub fn create_crd(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::RegistryResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registries/crd",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Delete the harbor's `Registry` CR. The operator's finalizer cascades the
    /// in-namespace children (Deployment/Service/route/ConfigMaps/creds Secret) and
    /// `registries` row CASCADEs away with the harbor-scoped FK; the harbor's Ceph
    /// RGW tenant + data are intentionally retained (the tenant outlives the registry).
    ///
    /// `DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registries/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn delete_crd(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registries/crd",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// Get the harbor's single registry. Reads from the console DB; status fields
    /// (`is_ready`, `external_endpoint`) are operator-synced via the internal
    /// `update_registry_status` endpoint.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::RegistryResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
