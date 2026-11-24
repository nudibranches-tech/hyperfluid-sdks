// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`Organizations::list`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct OrganizationsListOptions {
    /// The `name` query parameter.
    pub name: Option<String>,
    /// The `slug` query parameter.
    pub slug: Option<String>,
    /// The `limit` query parameter.
    pub limit: Option<i64>,
    /// The `offset` query parameter.
    pub offset: Option<i64>,
}

impl OrganizationsListOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            name: None,
            slug: None,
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

/// Query and header parameters of [`Organizations::check_name_availability`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct OrganizationsCheckNameAvailabilityOptions {
    /// The `slug` query parameter.
    pub slug: String,
}

impl OrganizationsCheckNameAvailabilityOptions {
    /// Options with the required parameters set.
    #[must_use]
    pub fn new(slug: impl Into<String>) -> Self {
        Self { slug: slug.into() }
    }
}

/// The organizations API, from the client's
/// [`organizations`](crate::api::Hyperfluid::organizations).
#[derive(Clone)]
pub struct Organizations {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for Organizations {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("Organizations")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl Organizations {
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

    /// `GET /api/v1/organizations`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn list(
        &self,
        options: impl Into<Option<OrganizationsListOptions>>,
    ) -> crate::api::Call<Vec<crate::models::Org>> {
        let OrganizationsListOptions {
            name,
            slug,
            limit,
            offset,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations")
            .with_optional_query_param("name", name)
            .with_optional_query_param("slug", slug)
            .with_optional_query_param("limit", limit)
            .with_optional_query_param("offset", offset)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 409, 500).
    pub fn create_crd(
        &self,
        create_organization_request_body: crate::models::CreateOrganizationRequestBody,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/crd")
            .with_body_param(create_organization_request_body)
            .with_options(&self.options)
            .empty(&self.cfg)
    }

    /// `GET /api/v1/organizations/name-availability`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn check_name_availability(
        &self,
        options: OrganizationsCheckNameAvailabilityOptions,
    ) -> crate::api::Call<crate::models::CheckOrganizationNameAvailabilityResponseData> {
        let OrganizationsCheckNameAvailabilityOptions { slug } = options;

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/name-availability")
            .with_query_param("slug", &slug)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve(&self, organization_id: uuid::Uuid) -> crate::api::Call<crate::models::Org> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}")
            .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/crd`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 500).
    pub fn delete_crd(&self, organization_id: uuid::Uuid) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/crd",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// Set (or clear) the org's per-org logs retention (ADR-0020).
    ///
    /// This is a query-time visibility clamp: the console never surfaces logs older
    /// than `logs_retention_days` to the org's members. Disk retention stays global
    /// (30d) — VictoriaLogs OSS has no per-tenant disk retention. `null` clears the
    /// clamp; a value must be within `1..=30`.
    ///
    /// Gated by `Permission::OrganizationUpdate` ("Change organization settings") —
    /// the same permission any org-settings mutation requires — plus the org
    /// member guard, mirroring the org detail route's scope.
    ///
    /// `PATCH /api/v1/organizations/{organization_id}/logs-retention`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 500).
    pub fn update_logs_retention(
        &self,
        organization_id: uuid::Uuid,
        set_organization_logs_retention_request_body: crate::models::SetOrganizationLogsRetentionRequestBody,
    ) -> crate::api::Call<crate::models::Org> {
        crate::request::Request::new(
            http::Method::PATCH,
            "/api/v1/organizations/{organization_id}/logs-retention",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_body_param(set_organization_logs_retention_request_body)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/overview`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn retrieve_overview(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::OrganizationOverviewResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/overview",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
