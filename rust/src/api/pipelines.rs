// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`Pipelines::list`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct PipelinesListOptions {
    /// Zero-based page index. Absent or omitted defaults to the first page.
    pub page: Option<i64>,
    /// Page size, clamped to `[1, 200]`. Absent defaults to 50.
    pub limit: Option<i64>,
    /// Case-insensitive substring match on the pipeline name. Absent matches
    /// every name.
    pub search: Option<String>,
    /// Exact, case-sensitive match on the pipeline name. Pipelines of two
    /// harbors may share a name: add `harbor_id` to name one of them. Absent
    /// matches every name.
    pub name: Option<String>,
    /// Filter by suspend state. Absent behaves like `all`.
    pub status: Option<PipelineStatusFilter>,
    /// Restrict to one harbor of this organization (exact match). Absent
    /// matches every pipeline in the org. The request is authorized against
    /// this harbor when it is given and against the whole organization when it
    /// is not, so a grant scoped to one harbor admits only a request that names
    /// that harbor.
    pub harbor_id: Option<uuid::Uuid>,
    /// Column to order by. Absent keeps the default, newest pipeline first
    /// (`created_at` descending).
    pub sort: Option<PipelineSort>,
    /// Sort direction; ignored when `sort` is absent. Defaults to `asc`.
    pub dir: Option<SortDir>,
}

impl PipelinesListOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            page: None,
            limit: None,
            search: None,
            name: None,
            status: None,
            harbor_id: None,
            sort: None,
            dir: None,
        }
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

    /// Sets the `search` query parameter.
    #[must_use]
    pub fn search(mut self, search: impl Into<String>) -> Self {
        self.search = Some(search.into());
        self
    }

    /// Sets the `search` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_search(mut self, search: Option<String>) -> Self {
        self.search = search;
        self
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

    /// Sets the `status` query parameter.
    #[must_use]
    pub fn status(mut self, status: impl Into<PipelineStatusFilter>) -> Self {
        self.status = Some(status.into());
        self
    }

    /// Sets the `status` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_status(mut self, status: Option<PipelineStatusFilter>) -> Self {
        self.status = status;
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

    /// Sets the `sort` query parameter.
    #[must_use]
    pub fn sort(mut self, sort: impl Into<PipelineSort>) -> Self {
        self.sort = Some(sort.into());
        self
    }

    /// Sets the `sort` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_sort(mut self, sort: Option<PipelineSort>) -> Self {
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

/// Query and header parameters of [`Pipelines::count_pipeline_refs`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct PipelinesCountPipelineRefsOptions {
    /// The `status` query parameter.
    pub status: Option<RefStatus>,
    /// The `key` query parameter.
    pub key: Option<String>,
    /// The `locked` query parameter.
    pub locked: Option<bool>,
    /// The `updated_at_before` query parameter.
    pub updated_at_before: Option<chrono::DateTime<chrono::Utc>>,
    /// The `updated_at_after` query parameter.
    pub updated_at_after: Option<chrono::DateTime<chrono::Utc>>,
}

impl PipelinesCountPipelineRefsOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            status: None,
            key: None,
            locked: None,
            updated_at_before: None,
            updated_at_after: None,
        }
    }

    /// Sets the `status` query parameter.
    #[must_use]
    pub fn status(mut self, status: impl Into<RefStatus>) -> Self {
        self.status = Some(status.into());
        self
    }

    /// Sets the `status` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_status(mut self, status: Option<RefStatus>) -> Self {
        self.status = status;
        self
    }

    /// Sets the `key` query parameter.
    #[must_use]
    pub fn key(mut self, key: impl Into<String>) -> Self {
        self.key = Some(key.into());
        self
    }

    /// Sets the `key` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_key(mut self, key: Option<String>) -> Self {
        self.key = key;
        self
    }

    /// Sets the `locked` query parameter.
    #[must_use]
    pub fn locked(mut self, locked: impl Into<bool>) -> Self {
        self.locked = Some(locked.into());
        self
    }

    /// Sets the `locked` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_locked(mut self, locked: Option<bool>) -> Self {
        self.locked = locked;
        self
    }

    /// Sets the `updated_at_before` query parameter.
    #[must_use]
    pub fn updated_at_before(
        mut self,
        updated_at_before: impl Into<chrono::DateTime<chrono::Utc>>,
    ) -> Self {
        self.updated_at_before = Some(updated_at_before.into());
        self
    }

    /// Sets the `updated_at_before` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_updated_at_before(
        mut self,
        updated_at_before: Option<chrono::DateTime<chrono::Utc>>,
    ) -> Self {
        self.updated_at_before = updated_at_before;
        self
    }

    /// Sets the `updated_at_after` query parameter.
    #[must_use]
    pub fn updated_at_after(
        mut self,
        updated_at_after: impl Into<chrono::DateTime<chrono::Utc>>,
    ) -> Self {
        self.updated_at_after = Some(updated_at_after.into());
        self
    }

    /// Sets the `updated_at_after` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_updated_at_after(
        mut self,
        updated_at_after: Option<chrono::DateTime<chrono::Utc>>,
    ) -> Self {
        self.updated_at_after = updated_at_after;
        self
    }
}

/// Query and header parameters of [`Pipelines::trigger`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct PipelinesTriggerOptions {
    /// `now` (the default) starts the run at once; `offpeak` starts it at the
    /// beginning of the next off-peak window, or at once when a window is open
    /// or the platform has no off-peak calendar in force.
    pub at: Option<TriggerAt>,
}

impl PipelinesTriggerOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { at: None }
    }

    /// Sets the `at` query parameter.
    #[must_use]
    pub fn at(mut self, at: impl Into<TriggerAt>) -> Self {
        self.at = Some(at.into());
        self
    }

    /// Sets the `at` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_at(mut self, at: Option<TriggerAt>) -> Self {
        self.at = at;
        self
    }
}

/// Query and header parameters of [`Pipelines::list_refs_list`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct PipelinesListRefsListOptions {
    /// The `pipeline_id` query parameter.
    pub pipeline_id: Option<uuid::Uuid>,
    /// The `pipeline_checksum` query parameter.
    pub pipeline_checksum: Option<String>,
    /// The `status` query parameter.
    pub status: Option<RefStatus>,
    /// The `key` query parameter.
    pub key: Option<String>,
    /// The `updated_at_before` query parameter.
    pub updated_at_before: Option<chrono::DateTime<chrono::Utc>>,
    /// The `updated_at_after` query parameter.
    pub updated_at_after: Option<chrono::DateTime<chrono::Utc>>,
    /// Whether to lock the references listed
    pub lock: Option<bool>,
    /// The `locked_by` query parameter.
    pub locked_by: Option<uuid::Uuid>,
    /// The `limit` query parameter.
    pub limit: Option<i64>,
    /// The `offset` query parameter.
    pub offset: Option<i64>,
}

impl PipelinesListRefsListOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            pipeline_id: None,
            pipeline_checksum: None,
            status: None,
            key: None,
            updated_at_before: None,
            updated_at_after: None,
            lock: None,
            locked_by: None,
            limit: None,
            offset: None,
        }
    }

    /// Sets the `pipeline_id` query parameter.
    #[must_use]
    pub fn pipeline_id(mut self, pipeline_id: impl Into<uuid::Uuid>) -> Self {
        self.pipeline_id = Some(pipeline_id.into());
        self
    }

    /// Sets the `pipeline_id` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_pipeline_id(mut self, pipeline_id: Option<uuid::Uuid>) -> Self {
        self.pipeline_id = pipeline_id;
        self
    }

    /// Sets the `pipeline_checksum` query parameter.
    #[must_use]
    pub fn pipeline_checksum(mut self, pipeline_checksum: impl Into<String>) -> Self {
        self.pipeline_checksum = Some(pipeline_checksum.into());
        self
    }

    /// Sets the `pipeline_checksum` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_pipeline_checksum(mut self, pipeline_checksum: Option<String>) -> Self {
        self.pipeline_checksum = pipeline_checksum;
        self
    }

    /// Sets the `status` query parameter.
    #[must_use]
    pub fn status(mut self, status: impl Into<RefStatus>) -> Self {
        self.status = Some(status.into());
        self
    }

    /// Sets the `status` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_status(mut self, status: Option<RefStatus>) -> Self {
        self.status = status;
        self
    }

    /// Sets the `key` query parameter.
    #[must_use]
    pub fn key(mut self, key: impl Into<String>) -> Self {
        self.key = Some(key.into());
        self
    }

    /// Sets the `key` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_key(mut self, key: Option<String>) -> Self {
        self.key = key;
        self
    }

    /// Sets the `updated_at_before` query parameter.
    #[must_use]
    pub fn updated_at_before(
        mut self,
        updated_at_before: impl Into<chrono::DateTime<chrono::Utc>>,
    ) -> Self {
        self.updated_at_before = Some(updated_at_before.into());
        self
    }

    /// Sets the `updated_at_before` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_updated_at_before(
        mut self,
        updated_at_before: Option<chrono::DateTime<chrono::Utc>>,
    ) -> Self {
        self.updated_at_before = updated_at_before;
        self
    }

    /// Sets the `updated_at_after` query parameter.
    #[must_use]
    pub fn updated_at_after(
        mut self,
        updated_at_after: impl Into<chrono::DateTime<chrono::Utc>>,
    ) -> Self {
        self.updated_at_after = Some(updated_at_after.into());
        self
    }

    /// Sets the `updated_at_after` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_updated_at_after(
        mut self,
        updated_at_after: Option<chrono::DateTime<chrono::Utc>>,
    ) -> Self {
        self.updated_at_after = updated_at_after;
        self
    }

    /// Sets the `lock` query parameter.
    #[must_use]
    pub fn lock(mut self, lock: impl Into<bool>) -> Self {
        self.lock = Some(lock.into());
        self
    }

    /// Sets the `lock` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_lock(mut self, lock: Option<bool>) -> Self {
        self.lock = lock;
        self
    }

    /// Sets the `locked_by` query parameter.
    #[must_use]
    pub fn locked_by(mut self, locked_by: impl Into<uuid::Uuid>) -> Self {
        self.locked_by = Some(locked_by.into());
        self
    }

    /// Sets the `locked_by` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_locked_by(mut self, locked_by: Option<uuid::Uuid>) -> Self {
        self.locked_by = locked_by;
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

/// The pipelines API, from the client's
/// [`pipelines`](crate::api::Hyperfluid::pipelines).
#[derive(Clone)]
pub struct Pipelines {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for Pipelines {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("Pipelines")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl Pipelines {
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

    /// The runs API, with the options of this one.
    #[must_use]
    pub fn runs(&self) -> super::PipelinesRuns {
        super::PipelinesRuns::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The stats API, with the options of this one.
    #[must_use]
    pub fn stats(&self) -> super::PipelinesStatsApi {
        super::PipelinesStatsApi::new(self.cfg.clone()).with_options(self.options.clone())
    }

    fn list_request(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<PipelinesListOptions>>,
    ) -> crate::api::Call<crate::models::PipelinesPage> {
        let PipelinesListOptions {
            page,
            limit,
            search,
            name,
            status,
            harbor_id,
            sort,
            dir,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/pipelines",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("page", page)
        .with_optional_query_param("limit", limit)
        .with_optional_query_param("search", search)
        .with_optional_query_param("name", name)
        .with_optional_query_param("status", status)
        .with_optional_query_param("harbor_id", harbor_id)
        .with_optional_query_param("sort", sort)
        .with_optional_query_param("dir", dir)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/pipelines`, a page at a time: awaiting the call gives the first
    /// [`Page`](crate::api::Page), [`items`](crate::api::PageCall::items) every
    /// [`PipelineResponseData`](crate::models::PipelineResponseData) across pages
    /// and [`pages`](crate::api::PageCall::pages) every page.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<PipelinesListOptions>>,
    ) -> crate::api::PageCall<crate::models::PipelinesPage, crate::models::PipelineResponseData>
    {
        static WALK: crate::api::pagination::Walk<PipelinesListOptions> =
            crate::api::pagination::Walk::Page {
                first: 0,
                get: |options| options.page,
                set: |options, position| options.page = Some(position),
            };
        let this = self.clone();
        let call = move |options: PipelinesListOptions| {
            this.list_request(organization_id.clone(), options)
        };
        crate::api::PageCall::new(
            options.into().unwrap_or_default(),
            WALK,
            crate::api::pages::PIPELINES_LIST,
            call,
        )
    }

    /// `POST /api/v1/organizations/{organization_id}/pipelines/test-imap-connection`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn test_imap_connection(
        &self,
        organization_id: uuid::Uuid,
        test_imap_connection_request: crate::models::TestImapConnectionRequest,
    ) -> crate::api::Call<crate::models::TestImapConnectionResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/pipelines/test-imap-connection",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_body_param(test_imap_connection_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/pipelines/test-s3-connection`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 422, 500).
    pub fn test_s3_connection(
        &self,
        organization_id: uuid::Uuid,
        test_s3_connection_request: crate::models::TestS3ConnectionRequest,
    ) -> crate::api::Call<crate::models::TestS3ConnectionResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/pipelines/test-s3-connection",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_body_param(test_s3_connection_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve(
        &self,
        organization_id: uuid::Uuid,
        pipeline_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::PipelineDetailResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("pipeline_id", pipeline_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn delete(
        &self,
        organization_id: uuid::Uuid,
        pipeline_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("pipeline_id", pipeline_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `PATCH /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 500).
    pub fn update(
        &self,
        organization_id: uuid::Uuid,
        pipeline_id: uuid::Uuid,
        update_pipeline_request: crate::models::UpdatePipelineRequest,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::PATCH,
            "/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("pipeline_id", pipeline_id, "simple", false)
        .with_body_param(update_pipeline_request)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// The settings of a pipeline as its edit form reads them, rebuilt from its
    /// stored definition. A key stored inline is never returned: its field is
    /// listed in `literal_credentials`, and an edit leaving it blank keeps it.
    ///
    /// `GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/config`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve_config(
        &self,
        organization_id: uuid::Uuid,
        pipeline_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::PipelineEditableConfig> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/config",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("pipeline_id", pipeline_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Update a pipeline's settings without recreating it: every setting it was
    /// created with, or only its schedule. See `UpdatePipelineConfigRequest`'s own
    /// doc comment for what stays fixed (name, environment, schedule kind).
    ///
    /// `PUT /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/config`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 500, 503, 504).
    pub fn update_config(
        &self,
        organization_id: uuid::Uuid,
        pipeline_id: uuid::Uuid,
        update_pipeline_config_request: crate::models::UpdatePipelineConfigRequest,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/config",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("pipeline_id", pipeline_id, "simple", false)
        .with_body_param(update_pipeline_config_request)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// Replace the egress lists attached to a pipeline, of any type. Allowed while a run is in progress.
    ///
    /// `PUT /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/egress`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 500).
    pub fn update_egress(
        &self,
        organization_id: uuid::Uuid,
        pipeline_id: uuid::Uuid,
        set_pipeline_egress_request: crate::models::SetPipelineEgressRequest,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/egress",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("pipeline_id", pipeline_id, "simple", false)
        .with_body_param(set_pipeline_egress_request)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// Restrict a pipeline to the platform's off-peak windows, or lift the
    /// restriction.
    ///
    /// A separate route rather than a field of the pipeline PATCH: that body is
    /// applied as stated, so an omitted field there means "automatic", and a
    /// client that only suspends a pipeline must not clear this setting.
    ///
    /// `PUT /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/off-peak`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn update_off_peak(
        &self,
        organization_id: uuid::Uuid,
        pipeline_id: uuid::Uuid,
        set_pipeline_off_peak_request: crate::models::SetPipelineOffPeakRequest,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/off-peak",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("pipeline_id", pipeline_id, "simple", false)
        .with_body_param(set_pipeline_off_peak_request)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// Refresh the S3 credentials of every S3 connection of a pipeline. `409` while
    /// the pipeline has a run in progress.
    ///
    /// Call it when the storage credentials of the organization changed, so that the scheduled runs use
    /// the new ones.
    ///
    /// `POST /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/refresh-credentials`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 500).
    pub fn refresh_credentials(
        &self,
        organization_id: uuid::Uuid,
        pipeline_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::RefreshCredentialsSummary> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/refresh-credentials",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("pipeline_id", pipeline_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/refs`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn count_pipeline_refs(
        &self,
        organization_id: uuid::Uuid,
        pipeline_id: uuid::Uuid,
        options: impl Into<Option<PipelinesCountPipelineRefsOptions>>,
    ) -> crate::api::Call<String> {
        let PipelinesCountPipelineRefsOptions {
            status,
            key,
            locked,
            updated_at_before,
            updated_at_after,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/refs",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("pipeline_id", pipeline_id, "simple", false)
        .with_optional_query_param("status", status)
        .with_optional_query_param("key", key)
        .with_optional_query_param("locked", locked)
        .with_optional_query_param("updated_at_before", updated_at_before)
        .with_optional_query_param("updated_at_after", updated_at_after)
        .with_options(&self.options)
        .text(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/resume`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 500).
    pub fn resume(
        &self,
        organization_id: uuid::Uuid,
        pipeline_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/resume",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("pipeline_id", pipeline_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/suspend`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409, 500).
    pub fn suspend(
        &self,
        organization_id: uuid::Uuid,
        pipeline_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/suspend",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("pipeline_id", pipeline_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/trigger`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 500).
    pub fn trigger(
        &self,
        organization_id: uuid::Uuid,
        pipeline_id: uuid::Uuid,
        options: impl Into<Option<PipelinesTriggerOptions>>,
    ) -> crate::api::Call<()> {
        let PipelinesTriggerOptions { at } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/trigger",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("pipeline_id", pipeline_id, "simple", false)
        .with_optional_query_param("at", at)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `POST /api/v1/refs/count`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn count_refs(
        &self,
        count_ref_request: crate::models::CountRefRequest,
    ) -> crate::api::Call<String> {
        crate::request::Request::new(http::Method::POST, "/api/v1/refs/count")
            .with_body_param(count_ref_request)
            .with_options(&self.options)
            .text(&self.cfg)
    }

    /// `GET /api/v1/refs/list`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn list_refs_list(
        &self,
        options: impl Into<Option<PipelinesListRefsListOptions>>,
    ) -> crate::api::Call<Vec<crate::models::Ref>> {
        let PipelinesListRefsListOptions {
            pipeline_id,
            pipeline_checksum,
            status,
            key,
            updated_at_before,
            updated_at_after,
            lock,
            locked_by,
            limit,
            offset,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/refs/list")
            .with_optional_query_param("pipeline_id", pipeline_id)
            .with_optional_query_param("pipeline_checksum", pipeline_checksum)
            .with_optional_query_param("status", status)
            .with_optional_query_param("key", key)
            .with_optional_query_param("updated_at_before", updated_at_before)
            .with_optional_query_param("updated_at_after", updated_at_after)
            .with_optional_query_param("lock", lock)
            .with_optional_query_param("locked_by", locked_by)
            .with_optional_query_param("limit", limit)
            .with_optional_query_param("offset", offset)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// Registers refs in bulk, each with the status its entry names (absent means
    /// `pending`).
    ///
    /// Insert-only: a `(pipeline_id, pipeline_checksum, key)` that already exists keeps
    /// the status it has and is NOT returned, so the reply is the rows actually created
    /// and a `200 []` means every key was already there. This route cannot promote an
    /// existing ref.
    ///
    /// `POST /api/v1/refs/many`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 422, 500).
    pub fn create_many_refs(
        &self,
        create_ref_request: Vec<crate::models::CreateRefRequest>,
    ) -> crate::api::Call<Vec<crate::models::Ref>> {
        crate::request::Request::new(http::Method::POST, "/api/v1/refs/many")
            .with_body_param(create_ref_request)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// `PUT /api/v1/refs/{key}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn update_ref(
        &self,
        key: &str,
        update_ref_request: crate::models::UpdateRefRequest,
    ) -> crate::api::Call<crate::models::Ref> {
        crate::request::Request::new(http::Method::PUT, "/api/v1/refs/{key}")
            .with_path_param("key", key)
            .with_body_param(update_ref_request)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// Create a pipeline. The configuration is a union discriminated by pipeline type.
    ///
    /// `POST /api/v2/pipelines`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 422, 500, 503, 504).
    pub fn create(
        &self,
        create_pipeline_request_v2: crate::models::CreatePipelineRequestV2,
    ) -> crate::api::Call<crate::models::PipelineResponseData> {
        crate::request::Request::new(http::Method::POST, "/api/v2/pipelines")
            .with_body_param(create_pipeline_request_v2)
            .with_options(&self.options)
            .json(&self.cfg)
    }
}
