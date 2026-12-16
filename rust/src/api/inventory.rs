// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`Inventory::retrieve_organization_overview`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct InventoryRetrieveOrganizationOverviewOptions {
    /// Only what needs attention, what is recent and the weekly count of this
    /// environment. The counts stay organization-wide.
    pub environment_id: Option<uuid::Uuid>,
}

impl InventoryRetrieveOrganizationOverviewOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            environment_id: None,
        }
    }

    /// Sets the `environment_id` query parameter.
    #[must_use]
    pub fn environment_id(mut self, environment_id: impl Into<uuid::Uuid>) -> Self {
        self.environment_id = Some(environment_id.into());
        self
    }

    /// Sets the `environment_id` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_environment_id(mut self, environment_id: Option<uuid::Uuid>) -> Self {
        self.environment_id = environment_id;
        self
    }
}

/// Query and header parameters of [`Inventory::list_organization_resources`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct InventoryListOrganizationResourcesOptions {
    /// Only resources the caller owns.
    pub mine: Option<bool>,
    /// Case-insensitive substring of the name.
    pub q: Option<String>,
    /// Zero-based page index. Absent defaults to the first page.
    pub page: Option<i64>,
    /// Page size, clamped to `[1, 100]`. Absent defaults to 50.
    pub per_page: Option<i64>,
    /// Column to order by. Absent keeps the default, name ascending.
    pub sort: Option<ResourceSort>,
    /// Sort direction; ignored when `sort` is absent. Defaults to `asc`.
    pub dir: Option<SortDir>,
    /// Keep only resources of any of these kinds. Repeat the parameter for
    /// several (`?kind=a&kind=b`). Absent: every kind.
    pub kind: Option<Vec<InventoryKind>>,
    /// Keep only resources of any of these environments. Repeat the parameter
    /// for several. Absent: every environment.
    pub environment_id: Option<Vec<uuid::Uuid>>,
    /// Keep only resources in any of these statuses. Repeat the parameter for
    /// several. Absent: every status.
    pub status: Option<Vec<InventoryStatus>>,
}

impl InventoryListOrganizationResourcesOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            mine: None,
            q: None,
            page: None,
            per_page: None,
            sort: None,
            dir: None,
            kind: None,
            environment_id: None,
            status: None,
        }
    }

    /// Sets the `mine` query parameter.
    #[must_use]
    pub fn mine(mut self, mine: impl Into<bool>) -> Self {
        self.mine = Some(mine.into());
        self
    }

    /// Sets the `mine` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_mine(mut self, mine: Option<bool>) -> Self {
        self.mine = mine;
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

    /// Sets the `page` query parameter.
    #[must_use]
    pub fn page(mut self, page: impl Into<i64>) -> Self {
        self.page = Some(page.into());
        self
    }

    /// Sets the `page` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_page(mut self, page: Option<i64>) -> Self {
        self.page = page;
        self
    }

    /// Sets the `per_page` query parameter.
    #[must_use]
    pub fn per_page(mut self, per_page: impl Into<i64>) -> Self {
        self.per_page = Some(per_page.into());
        self
    }

    /// Sets the `per_page` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_per_page(mut self, per_page: Option<i64>) -> Self {
        self.per_page = per_page;
        self
    }

    /// Sets the `sort` query parameter.
    #[must_use]
    pub fn sort(mut self, sort: impl Into<ResourceSort>) -> Self {
        self.sort = Some(sort.into());
        self
    }

    /// Sets the `sort` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_sort(mut self, sort: Option<ResourceSort>) -> Self {
        self.sort = sort;
        self
    }

    /// Sets the `dir` query parameter.
    #[must_use]
    pub fn dir(mut self, dir: impl Into<SortDir>) -> Self {
        self.dir = Some(dir.into());
        self
    }

    /// Sets the `dir` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_dir(mut self, dir: Option<SortDir>) -> Self {
        self.dir = dir;
        self
    }

    /// Sets the `kind` query parameter.
    #[must_use]
    pub fn kind(mut self, kind: impl Into<Vec<InventoryKind>>) -> Self {
        self.kind = Some(kind.into());
        self
    }

    /// Sets the `kind` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_kind(mut self, kind: Option<Vec<InventoryKind>>) -> Self {
        self.kind = kind;
        self
    }

    /// Sets the `environment_id` query parameter.
    #[must_use]
    pub fn environment_id(mut self, environment_id: impl Into<Vec<uuid::Uuid>>) -> Self {
        self.environment_id = Some(environment_id.into());
        self
    }

    /// Sets the `environment_id` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_environment_id(mut self, environment_id: Option<Vec<uuid::Uuid>>) -> Self {
        self.environment_id = environment_id;
        self
    }

    /// Sets the `status` query parameter.
    #[must_use]
    pub fn status(mut self, status: impl Into<Vec<InventoryStatus>>) -> Self {
        self.status = Some(status.into());
        self
    }

    /// Sets the `status` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_status(mut self, status: Option<Vec<InventoryStatus>>) -> Self {
        self.status = status;
        self
    }
}

/// The inventory API, from the client's
/// [`inventory`](crate::api::Hyperfluid::inventory).
#[derive(Clone)]
pub struct Inventory {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for Inventory {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("Inventory")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl Inventory {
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

    /// What the caller has deployed in the organization: counts per kind and
    /// environment, what needs attention and what was created lately. Read from the
    /// database only, and limited to what the caller's own list pages would show.
    ///
    /// `GET /api/v1/organizations/{organization_id}/overview`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500, 503).
    pub fn retrieve_organization_overview(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<InventoryRetrieveOrganizationOverviewOptions>>,
    ) -> crate::api::Call<crate::models::OrgHomeResponse> {
        let InventoryRetrieveOrganizationOverviewOptions { environment_id } =
            options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/overview",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("environment_id", environment_id)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// The resources the caller may see, with the filters of the home page.
    ///
    /// `GET /api/v1/organizations/{organization_id}/resources`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 500, 503).
    pub fn list_organization_resources(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<InventoryListOrganizationResourcesOptions>>,
    ) -> crate::api::Call<crate::models::OrgResourcesResponse> {
        let InventoryListOrganizationResourcesOptions {
            mine,
            q,
            page,
            per_page,
            sort,
            dir,
            kind,
            environment_id,
            status,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/resources",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("mine", mine)
        .with_optional_query_param("q", q)
        .with_optional_query_param("page", page)
        .with_optional_query_param("per_page", per_page)
        .with_optional_query_param("sort", sort)
        .with_optional_query_param("dir", dir)
        .with_optional_exploded_query_param("kind", kind)
        .with_optional_exploded_query_param("environment_id", environment_id)
        .with_optional_exploded_query_param("status", status)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
