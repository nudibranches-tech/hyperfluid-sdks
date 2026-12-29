// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`ManagedPostgreSqLsHarborsManagedPostgresqls::list`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct ManagedPostgreSqLsHarborsManagedPostgresqlsListOptions {
    /// Keep only the resource with this exact slug (case-sensitive). Absent:
    /// no slug filter.
    pub slug: Option<String>,
}

impl ManagedPostgreSqLsHarborsManagedPostgresqlsListOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { slug: None }
    }

    /// Sets the `slug` query parameter.
    #[must_use]
    pub fn slug(mut self, slug: impl Into<String>) -> Self {
        self.slug = Some(slug.into());
        self
    }

    /// Sets the `slug` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_slug(mut self, slug: Option<String>) -> Self {
        self.slug = slug;
        self
    }
}

/// The managed postgre sq ls harbors managed postgresqls API, from
/// [`ManagedPostgreSqLsHarbors::managed_postgresqls`](crate::api::ManagedPostgreSqLsHarbors::managed_postgresqls).
#[derive(Clone)]
pub struct ManagedPostgreSqLsHarborsManagedPostgresqls {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for ManagedPostgreSqLsHarborsManagedPostgresqls {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("ManagedPostgreSqLsHarborsManagedPostgresqls")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl ManagedPostgreSqLsHarborsManagedPostgresqls {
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

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        options: impl Into<Option<ManagedPostgreSqLsHarborsManagedPostgresqlsListOptions>>,
    ) -> crate::api::Call<Vec<crate::models::ManagedPostgresqlResponse>> {
        let ManagedPostgreSqLsHarborsManagedPostgresqlsListOptions { slug } =
            options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_optional_query_param("slug", slug)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 422, 500).
    pub fn create_crd(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        create_managed_postgresql_crd_request_body: crate::models::CreateManagedPostgresqlCrdRequestBody,
    ) -> crate::api::Call<crate::models::ManagedPostgresqlResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls/crd",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_body_param(create_managed_postgresql_crd_request_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
