// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`AccessRequestsAccess::list_inventory`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct AccessRequestsAccessListInventoryOptions {
    /// Keep the lines that answer one question.
    pub filter: Option<InventoryFilter>,
    /// Only the access that reaches this environment.
    pub harbor_id: Option<uuid::Uuid>,
    /// `user` or `service_account`; with `principal_id`, only that principal's
    /// access.
    pub principal_type: Option<String>,
    /// The `principal_id` query parameter.
    pub principal_id: Option<uuid::Uuid>,
    /// The `next_cursor` of the previous page.
    pub cursor: Option<String>,
    /// Lines per page: 50 by default, 200 at most.
    pub limit: Option<i32>,
    /// Column to order the lines by, over every page. Absent keeps the
    /// default, by principal.
    pub sort: Option<AccessInventorySort>,
    /// Sort direction; ignored when `sort` is absent. Defaults to `asc`.
    pub dir: Option<SortDir>,
}

impl AccessRequestsAccessListInventoryOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            filter: None,
            harbor_id: None,
            principal_type: None,
            principal_id: None,
            cursor: None,
            limit: None,
            sort: None,
            dir: None,
        }
    }

    /// Sets the `filter` query parameter.
    #[must_use]
    pub fn filter(mut self, filter: impl Into<InventoryFilter>) -> Self {
        self.filter = Some(filter.into());
        self
    }

    /// Sets the `filter` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_filter(mut self, filter: Option<InventoryFilter>) -> Self {
        self.filter = filter;
        self
    }

    /// Sets the `harbor_id` query parameter.
    #[must_use]
    pub fn harbor_id(mut self, harbor_id: impl Into<uuid::Uuid>) -> Self {
        self.harbor_id = Some(harbor_id.into());
        self
    }

    /// Sets the `harbor_id` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_harbor_id(mut self, harbor_id: Option<uuid::Uuid>) -> Self {
        self.harbor_id = harbor_id;
        self
    }

    /// Sets the `principal_type` query parameter.
    #[must_use]
    pub fn principal_type(mut self, principal_type: impl Into<String>) -> Self {
        self.principal_type = Some(principal_type.into());
        self
    }

    /// Sets the `principal_type` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_principal_type(mut self, principal_type: Option<String>) -> Self {
        self.principal_type = principal_type;
        self
    }

    /// Sets the `principal_id` query parameter.
    #[must_use]
    pub fn principal_id(mut self, principal_id: impl Into<uuid::Uuid>) -> Self {
        self.principal_id = Some(principal_id.into());
        self
    }

    /// Sets the `principal_id` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_principal_id(mut self, principal_id: Option<uuid::Uuid>) -> Self {
        self.principal_id = principal_id;
        self
    }

    /// Sets the `cursor` query parameter.
    #[must_use]
    pub fn cursor(mut self, cursor: impl Into<String>) -> Self {
        self.cursor = Some(cursor.into());
        self
    }

    /// Sets the `cursor` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_cursor(mut self, cursor: Option<String>) -> Self {
        self.cursor = cursor;
        self
    }

    /// Sets the `limit` query parameter.
    #[must_use]
    pub fn limit(mut self, limit: impl Into<i32>) -> Self {
        self.limit = Some(limit.into());
        self
    }

    /// Sets the `limit` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_limit(mut self, limit: Option<i32>) -> Self {
        self.limit = limit;
        self
    }

    /// Sets the `sort` query parameter.
    #[must_use]
    pub fn sort(mut self, sort: impl Into<AccessInventorySort>) -> Self {
        self.sort = Some(sort.into());
        self
    }

    /// Sets the `sort` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_sort(mut self, sort: Option<AccessInventorySort>) -> Self {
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
}

/// The access requests access API, from
/// [`AccessRequests::access`](crate::api::AccessRequests::access).
#[derive(Clone)]
pub struct AccessRequestsAccess {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for AccessRequestsAccess {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("AccessRequestsAccess")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl AccessRequestsAccess {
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

    /// The direct changes API, with the options of this one.
    #[must_use]
    pub fn direct_changes(&self) -> super::AccessRequestsAccessDirectChanges {
        super::AccessRequestsAccessDirectChanges::new(self.cfg.clone())
            .with_options(self.options.clone())
    }

    fn list_inventory_request(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<AccessRequestsAccessListInventoryOptions>>,
    ) -> crate::api::Call<crate::models::AccessInventoryPage> {
        let AccessRequestsAccessListInventoryOptions {
            filter,
            harbor_id,
            principal_type,
            principal_id,
            cursor,
            limit,
            sort,
            dir,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/access/inventory",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("filter", filter)
        .with_optional_query_param("harbor_id", harbor_id)
        .with_optional_query_param("principal_type", principal_type)
        .with_optional_query_param("principal_id", principal_id)
        .with_optional_query_param("cursor", cursor)
        .with_optional_query_param("limit", limit)
        .with_optional_query_param("sort", sort)
        .with_optional_query_param("dir", dir)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// The access of the whole organization, by person, with who wrote it.
    ///
    /// For a holder of `grant:read`: one line per source of access of each member
    /// and service account (the lines of `me/access`, for everyone), sorted by
    /// principal (or by `sort` and `dir`) and paged by `cursor`, an offset: a new
    /// order starts again from the first page. `filter` keeps the lines that
    /// answer one question; `harbor_id` keeps the access that reaches an environment;
    /// `principal_type` and `principal_id` keep one principal. `counts` says how
    /// many lines answer each question over the lines the environment and principal
    /// keep, so a screen can show its tiles without asking five times. A deny is not
    /// access and is not listed. Addresses are never returned.
    ///
    /// `GET /api/v1/organizations/{organization_id}/access/inventory`, a page at a time: awaiting the call gives the first
    /// [`Page`](crate::api::Page), [`items`](crate::api::PageCall::items) every
    /// [`AccessLine`](crate::models::AccessLine) across pages
    /// and [`pages`](crate::api::PageCall::pages) every page.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404).
    pub fn list_inventory(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<AccessRequestsAccessListInventoryOptions>>,
    ) -> crate::api::PageCall<crate::models::AccessInventoryPage, crate::models::AccessLine> {
        static WALK: crate::api::pagination::Walk<AccessRequestsAccessListInventoryOptions> =
            crate::api::pagination::Walk::Cursor {
                get: |options| options.cursor.clone(),
                set: |options, cursor| options.cursor = Some(cursor),
                before: None,
            };
        let this = self.clone();
        let call = move |options: AccessRequestsAccessListInventoryOptions| {
            this.list_inventory_request(organization_id.clone(), options)
        };
        crate::api::PageCall::new(
            options.into().unwrap_or_default(),
            WALK,
            crate::api::pages::ACCESS_REQUESTS_ACCESS_LIST_INVENTORY,
            call,
        )
    }

    /// Every source of your own access, with who wrote it.
    ///
    /// One line per source: an organization role, a role bound on a scope, a
    /// permission granted to you, and what you hold through a group. Each line
    /// names the request that wrote it (and, where the organization allows, who
    /// decided it), or the member or service account that wrote it without a
    /// request, with the approval rule that write stepped around. `can_relinquish`
    /// and `can_renew` are true only on access a request wrote. A deny is not
    /// access and is not listed. Addresses are never returned.
    ///
    /// `GET /api/v1/organizations/{organization_id}/me/access`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
    ) -> crate::api::Call<Vec<crate::models::AccessLine>> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/me/access",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
