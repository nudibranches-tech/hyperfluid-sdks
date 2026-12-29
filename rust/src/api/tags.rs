// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`Tags::list`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct TagsListOptions {
    /// Keep the tags containing this, case-insensitively.
    pub q: Option<String>,
    /// How many tags at most, clamped to `[1, 1000]`. Absent defaults to 200.
    pub limit: Option<i64>,
    /// Keep only these kinds. Repeat the parameter for several
    /// (`?kind=a&kind=b`). Absent: every kind.
    pub kind: Option<Vec<TaggedKind>>,
}

impl TagsListOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            q: None,
            limit: None,
            kind: None,
        }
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

    /// Sets the `kind` query parameter.
    #[must_use]
    pub fn kind(mut self, kind: impl Into<Vec<TaggedKind>>) -> Self {
        self.kind = Some(kind.into());
        self
    }

    /// Sets the `kind` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_kind(mut self, kind: Option<Vec<TaggedKind>>) -> Self {
        self.kind = kind;
        self
    }
}

/// Query and header parameters of [`Tags::list_resources`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct TagsListResourcesOptions {
    /// The `next_cursor` of the previous page, unchanged, with the same tags
    /// and kinds. Absent: from the start.
    pub cursor: Option<String>,
    /// The most resources to return, clamped to `[1, 100]`. Absent defaults
    /// to 50.
    pub per_page: Option<i64>,
    /// Keep only the rows carrying at least one of these tags. Repeat the
    /// parameter for several (`?tags=a&tags=b`). Absent, or only empty
    /// values: no tag filter.
    pub tags: Option<Vec<String>>,
    /// Keep only these kinds. Repeat the parameter for several
    /// (`?kind=a&kind=b`). Absent: every kind.
    pub kind: Option<Vec<TaggedKind>>,
}

impl TagsListResourcesOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            cursor: None,
            per_page: None,
            tags: None,
            kind: None,
        }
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

    /// Sets the `tags` query parameter.
    #[must_use]
    pub fn tags(mut self, tags: impl Into<Vec<String>>) -> Self {
        self.tags = Some(tags.into());
        self
    }

    /// Sets the `tags` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_tags(mut self, tags: Option<Vec<String>>) -> Self {
        self.tags = tags;
        self
    }

    /// Sets the `kind` query parameter.
    #[must_use]
    pub fn kind(mut self, kind: impl Into<Vec<TaggedKind>>) -> Self {
        self.kind = Some(kind.into());
        self
    }

    /// Sets the `kind` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_kind(mut self, kind: Option<Vec<TaggedKind>>) -> Self {
        self.kind = kind;
        self
    }
}

/// The tags API, from the client's
/// [`tags`](crate::api::Hyperfluid::tags).
#[derive(Clone)]
pub struct Tags {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for Tags {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("Tags")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl Tags {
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

    /// Every tag of the organization's resources the caller may read, with how
    /// many resources of each kind carry it. Rows are those the environment and
    /// organization read gates let through, as on the kinds' own list pages; a
    /// tag found only on rows outside them is never listed, nor counted.
    ///
    /// `GET /api/v1/organizations/{organization_id}/tags`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 500, 503).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<TagsListOptions>>,
    ) -> crate::api::Call<crate::models::OrgTagsResponse> {
        let TagsListOptions { q, limit, kind } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/tags",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("q", q)
        .with_optional_query_param("limit", limit)
        .with_optional_exploded_query_param("kind", kind)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    fn list_resources_request(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<TagsListResourcesOptions>>,
    ) -> crate::api::Call<crate::models::TaggedResourcesResponse> {
        let TagsListResourcesOptions {
            cursor,
            per_page,
            tags,
            kind,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/tags/resources",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("cursor", cursor)
        .with_optional_query_param("per_page", per_page)
        .with_optional_exploded_query_param("tags", tags)
        .with_optional_exploded_query_param("kind", kind)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// The resources the caller may read that carry any of `tags`, across kinds.
    /// Each one is also checked at its own authorization path, so a deny on one
    /// resource hides it here as it does on its own page.
    ///
    /// A request examines a bounded number of matches. When it reaches the bound
    /// before the page is full, it returns what it found so far with a
    /// `next_cursor`: a short or an empty page with a `next_cursor` means "keep
    /// going", not "nothing matches". Only a `null` `next_cursor` is the end.
    ///
    /// `GET /api/v1/organizations/{organization_id}/tags/resources`, a page at a time: awaiting the call gives the first
    /// [`Page`](crate::api::Page), [`items`](crate::api::PageCall::items) every
    /// [`TaggedResource`](crate::models::TaggedResource) across pages
    /// and [`pages`](crate::api::PageCall::pages) every page.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 500, 503).
    pub fn list_resources(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<TagsListResourcesOptions>>,
    ) -> crate::api::PageCall<crate::models::TaggedResourcesResponse, crate::models::TaggedResource>
    {
        static WALK: crate::api::pagination::Walk<TagsListResourcesOptions> =
            crate::api::pagination::Walk::Cursor {
                get: |options| options.cursor.clone(),
                set: |options, cursor| options.cursor = Some(cursor),
                before: None,
            };
        let this = self.clone();
        let call = move |options: TagsListResourcesOptions| {
            this.list_resources_request(organization_id.clone(), options)
        };
        crate::api::PageCall::new(
            options.into().unwrap_or_default(),
            WALK,
            crate::api::pages::TAGS_LIST_RESOURCES,
            call,
        )
    }

    /// Renames, merges or deletes tags on every resource the caller may edit, in
    /// one transaction. No permission of its own: the environment and
    /// organization edit gates of each kind pick the candidates, then each row is
    /// checked at the path its own edit route resolves, so a deny on one resource
    /// holds here too. Rows the caller may read but not edit are left as they are
    /// and counted in `skipped`; rows they cannot read are neither touched nor
    /// counted, so a tag can end up split across environments. Platform secrets
    /// are never touched. `dry_run` counts without writing.
    ///
    /// `POST /api/v1/organizations/{organization_id}/tags/rewrite`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 409, 500, 503).
    pub fn rewrite(
        &self,
        organization_id: uuid::Uuid,
        tag_rewrite_request: crate::models::TagRewriteRequest,
    ) -> crate::api::Call<crate::models::TagRewriteResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/tags/rewrite",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_body_param(tag_rewrite_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
