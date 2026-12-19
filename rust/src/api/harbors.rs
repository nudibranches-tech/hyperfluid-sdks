// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`Harbors::list_data_docks`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct HarborsListDataDocksOptions {
    /// Filter by exact data dock slug (slugs are unique within a harbor).
    pub slug: Option<String>,
}

impl HarborsListDataDocksOptions {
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

/// Query and header parameters of [`Harbors::list`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct HarborsListOptions {
    /// Exact name.
    pub name: Option<String>,
    /// Exact slug.
    pub slug: Option<String>,
    /// A substring of the name or the slug, case-insensitive. Combines with the exact filters.
    pub q: Option<String>,
    /// The `limit` query parameter.
    pub limit: Option<i64>,
    /// The `offset` query parameter.
    pub offset: Option<i64>,
}

impl HarborsListOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            name: None,
            slug: None,
            q: None,
            limit: None,
            offset: None,
        }
    }

    /// Sets the `name` query parameter.
    #[must_use]
    pub fn name(mut self, name: impl Into<String>) -> Self {
        self.name = Some(name.into());
        self
    }

    /// Sets the `name` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_name(mut self, name: Option<String>) -> Self {
        self.name = name;
        self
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

    /// Sets the `q` query parameter.
    #[must_use]
    pub fn q(mut self, q: impl Into<String>) -> Self {
        self.q = Some(q.into());
        self
    }

    /// Sets the `q` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_q(mut self, q: Option<String>) -> Self {
        self.q = q;
        self
    }

    /// Sets the `limit` query parameter.
    #[must_use]
    pub fn limit(mut self, limit: impl Into<i64>) -> Self {
        self.limit = Some(limit.into());
        self
    }

    /// Sets the `limit` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_limit(mut self, limit: Option<i64>) -> Self {
        self.limit = limit;
        self
    }

    /// Sets the `offset` query parameter.
    #[must_use]
    pub fn offset(mut self, offset: impl Into<i64>) -> Self {
        self.offset = Some(offset.into());
        self
    }

    /// Sets the `offset` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_offset(mut self, offset: Option<i64>) -> Self {
        self.offset = offset;
        self
    }
}

/// The harbors API, from the client's
/// [`harbors`](crate::api::Hyperfluid::harbors).
#[derive(Clone)]
pub struct Harbors {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for Harbors {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("Harbors")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl Harbors {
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

    /// The crd API, with the options of this one.
    #[must_use]
    pub fn crd(&self) -> super::HarborsCrd {
        super::HarborsCrd::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// `GET /api/v1/harbors/{harbor_id}/data-docks`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_data_docks(
        &self,
        harbor_id: uuid::Uuid,
        options: impl Into<Option<HarborsListDataDocksOptions>>,
    ) -> crate::api::Call<Vec<crate::models::DataDockExternalResponseData>> {
        let HarborsListDataDocksOptions { slug } = options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/harbors/{harbor_id}/data-docks")
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_optional_query_param("slug", slug)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// `POST /api/v1/harbors/{harbor_id}/sql-engine/enable`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 422, 429, 500).
    pub fn enable_sql_engine(
        &self,
        harbor_id: uuid::Uuid,
        enable_sql_engine_request: crate::models::EnableSqlEngineRequest,
    ) -> crate::api::Call<crate::models::EnableSqlEngineResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/harbors/{harbor_id}/sql-engine/enable",
        )
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_body_param(enable_sql_engine_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/environments/directory`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list_organization_environments_directory(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::EnvironmentDirectoryEntry>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/environments/directory",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Lists the harbors the caller may read: all of them with an org-wide
    /// `harbor:read`, otherwise only those a harbor-scoped grant reaches.
    ///
    /// `GET /api/v1/organizations/{organization_id}/harbors`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<HarborsListOptions>>,
    ) -> crate::api::Call<Vec<crate::models::Harbor>> {
        let HarborsListOptions {
            name,
            slug,
            q,
            limit,
            offset,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("name", name)
        .with_optional_query_param("slug", slug)
        .with_optional_query_param("q", q)
        .with_optional_query_param("limit", limit)
        .with_optional_query_param("offset", offset)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/governance`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve_governance(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::EnvironmentGovernance> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/governance",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/governance`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn update_governance(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        environment_governance: crate::models::EnvironmentGovernance,
    ) -> crate::api::Call<crate::models::EnvironmentGovernance> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/governance",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_body_param(environment_governance)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/network-isolation`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve_network_isolation(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::HarborNetworkIsolationResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/network-isolation",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Switch a harbor between `lenient` and `strict` east-west isolation.
    ///
    /// Writes `spec.networkIsolation` on the Harbor CR; the operator re-renders
    /// the network policies of the harbor's workloads on its next reconcile.
    ///
    /// `PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/network-isolation`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn update_network_isolation(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        set_harbor_network_isolation_request: crate::models::SetHarborNetworkIsolationRequest,
    ) -> crate::api::Call<crate::models::HarborNetworkIsolationResponse> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/network-isolation",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("harbor_id", harbor_id, "simple", false)
        .with_body_param(set_harbor_network_isolation_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
