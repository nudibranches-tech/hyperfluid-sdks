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
    /// Filter by suspend state. Absent behaves like `all`.
    pub status: Option<PipelineStatusFilter>,
    /// Restrict to one harbor of this organization (exact match). Absent
    /// matches every pipeline in the org.
    pub harbor_id: Option<uuid::Uuid>,
}

impl PipelinesListOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            page: None,
            limit: None,
            search: None,
            status: None,
            harbor_id: None,
        }
    }

    /// Sets the `page` query parameter.
    #[must_use]
    pub fn page(mut self, page: impl Into<i64>) -> Self {
        self.page = Some(page.into());
        self
    }

    /// Sets the `limit` query parameter.
    #[must_use]
    pub fn limit(mut self, limit: impl Into<i64>) -> Self {
        self.limit = Some(limit.into());
        self
    }

    /// Sets the `search` query parameter.
    #[must_use]
    pub fn search(mut self, search: impl Into<String>) -> Self {
        self.search = Some(search.into());
        self
    }

    /// Sets the `status` query parameter.
    #[must_use]
    pub fn status(mut self, status: impl Into<PipelineStatusFilter>) -> Self {
        self.status = Some(status.into());
        self
    }

    /// Sets the `harbor_id` query parameter.
    #[must_use]
    pub fn harbor_id(mut self, harbor_id: impl Into<uuid::Uuid>) -> Self {
        self.harbor_id = Some(harbor_id.into());
        self
    }
}

/// Query and header parameters of [`Pipelines::get_pipelines_stats`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct PipelinesGetPipelinesStatsOptions {
    /// Restrict the counts and `recent` rows to one harbor of this organization
    /// (exact match). Absent covers the whole org.
    pub harbor_id: Option<uuid::Uuid>,
}

impl PipelinesGetPipelinesStatsOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { harbor_id: None }
    }

    /// Sets the `harbor_id` query parameter.
    #[must_use]
    pub fn harbor_id(mut self, harbor_id: impl Into<uuid::Uuid>) -> Self {
        self.harbor_id = Some(harbor_id.into());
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

    /// Sets the `key` query parameter.
    #[must_use]
    pub fn key(mut self, key: impl Into<String>) -> Self {
        self.key = Some(key.into());
        self
    }

    /// Sets the `locked` query parameter.
    #[must_use]
    pub fn locked(mut self, locked: impl Into<bool>) -> Self {
        self.locked = Some(locked.into());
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

    /// Sets the `updated_at_after` query parameter.
    #[must_use]
    pub fn updated_at_after(
        mut self,
        updated_at_after: impl Into<chrono::DateTime<chrono::Utc>>,
    ) -> Self {
        self.updated_at_after = Some(updated_at_after.into());
        self
    }
}

/// Query and header parameters of [`Pipelines::list_run_logs`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct PipelinesListRunLogsOptions {
    /// The `range` query parameter.
    pub range: Option<MetricsRange>,
    /// Optional free-text search term, matched against the log message.
    /// Embedded as an escaped, case-insensitive LogsQL regex filter — never
    /// raw query syntax. Interpreted according to `search_mode`.
    pub search: Option<String>,
    /// How to interpret `search`: `text` (default, case-insensitive substring)
    /// or `regex` (a validated RE2 pattern). Ignored when `search` is empty.
    pub search_mode: Option<SearchMode>,
    /// Optional exact `kubernetes.pod_name` source filter (one entry from the
    /// `sources` facet). Validated as a plausible k8s name and embedded as an
    /// exact `:=` filter.
    pub pod: Option<String>,
    /// Optional exact `kubernetes.container_name` source filter (one entry from
    /// the `sources` facet). Validated as a plausible k8s name and embedded as
    /// an exact `:=` filter.
    pub container: Option<String>,
    /// Optional CRI stream filter (`stdout` | `stderr`). Maps to a static exact
    /// `stream:="…"` LogsQL filter.
    pub stream: Option<LogStream>,
    /// Optional severity filter. Maps to a static case-insensitive
    /// prefix-token LogsQL clause over the unstructured message text
    /// (heuristic — see ADR-0020; false positives accepted).
    pub level: Option<LogLevel>,
    /// Optional custom window start (unix epoch SECONDS). When BOTH `start`
    /// and `end` are provided they define the query window and `range` is
    /// ignored; otherwise `range` applies. The effective (possibly
    /// org-retention-clamped) window is echoed back in the response
    /// `start`/`end` fields.
    pub start: Option<i64>,
    /// Optional custom window end (unix epoch SECONDS). See `start`. May be
    /// slightly in the future (client clock slack); it is clamped to "now".
    pub end: Option<i64>,
    /// Maximum number of entries to return (clamped to 1..=1000, default 500).
    pub limit: Option<i32>,
}

impl PipelinesListRunLogsOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            range: None,
            search: None,
            search_mode: None,
            pod: None,
            container: None,
            stream: None,
            level: None,
            start: None,
            end: None,
            limit: None,
        }
    }

    /// Sets the `range` query parameter.
    #[must_use]
    pub fn range(mut self, range: impl Into<MetricsRange>) -> Self {
        self.range = Some(range.into());
        self
    }

    /// Sets the `search` query parameter.
    #[must_use]
    pub fn search(mut self, search: impl Into<String>) -> Self {
        self.search = Some(search.into());
        self
    }

    /// Sets the `search_mode` query parameter.
    #[must_use]
    pub fn search_mode(mut self, search_mode: impl Into<SearchMode>) -> Self {
        self.search_mode = Some(search_mode.into());
        self
    }

    /// Sets the `pod` query parameter.
    #[must_use]
    pub fn pod(mut self, pod: impl Into<String>) -> Self {
        self.pod = Some(pod.into());
        self
    }

    /// Sets the `container` query parameter.
    #[must_use]
    pub fn container(mut self, container: impl Into<String>) -> Self {
        self.container = Some(container.into());
        self
    }

    /// Sets the `stream` query parameter.
    #[must_use]
    pub fn stream(mut self, stream: impl Into<LogStream>) -> Self {
        self.stream = Some(stream.into());
        self
    }

    /// Sets the `level` query parameter.
    #[must_use]
    pub fn level(mut self, level: impl Into<LogLevel>) -> Self {
        self.level = Some(level.into());
        self
    }

    /// Sets the `start` query parameter.
    #[must_use]
    pub fn start(mut self, start: impl Into<i64>) -> Self {
        self.start = Some(start.into());
        self
    }

    /// Sets the `end` query parameter.
    #[must_use]
    pub fn end(mut self, end: impl Into<i64>) -> Self {
        self.end = Some(end.into());
        self
    }

    /// Sets the `limit` query parameter.
    #[must_use]
    pub fn limit(mut self, limit: impl Into<i32>) -> Self {
        self.limit = Some(limit.into());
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

    /// Sets the `pipeline_checksum` query parameter.
    #[must_use]
    pub fn pipeline_checksum(mut self, pipeline_checksum: impl Into<String>) -> Self {
        self.pipeline_checksum = Some(pipeline_checksum.into());
        self
    }

    /// Sets the `status` query parameter.
    #[must_use]
    pub fn status(mut self, status: impl Into<RefStatus>) -> Self {
        self.status = Some(status.into());
        self
    }

    /// Sets the `key` query parameter.
    #[must_use]
    pub fn key(mut self, key: impl Into<String>) -> Self {
        self.key = Some(key.into());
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

    /// Sets the `updated_at_after` query parameter.
    #[must_use]
    pub fn updated_at_after(
        mut self,
        updated_at_after: impl Into<chrono::DateTime<chrono::Utc>>,
    ) -> Self {
        self.updated_at_after = Some(updated_at_after.into());
        self
    }

    /// Sets the `lock` query parameter.
    #[must_use]
    pub fn lock(mut self, lock: impl Into<bool>) -> Self {
        self.lock = Some(lock.into());
        self
    }

    /// Sets the `locked_by` query parameter.
    #[must_use]
    pub fn locked_by(mut self, locked_by: impl Into<uuid::Uuid>) -> Self {
        self.locked_by = Some(locked_by.into());
        self
    }

    /// Sets the `limit` query parameter.
    #[must_use]
    pub fn limit(mut self, limit: impl Into<i64>) -> Self {
        self.limit = Some(limit.into());
        self
    }

    /// Sets the `offset` query parameter.
    #[must_use]
    pub fn offset(mut self, offset: impl Into<i64>) -> Self {
        self.offset = Some(offset.into());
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

    /// `GET /api/v1/organizations/{organization_id}/pipelines`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn list(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<PipelinesListOptions>>,
    ) -> crate::api::Call<crate::models::PipelinesPage> {
        let PipelinesListOptions {
            page,
            limit,
            search,
            status,
            harbor_id,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/pipelines",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_optional_query_param("page", page)
        .with_optional_query_param("limit", limit)
        .with_optional_query_param("search", search)
        .with_optional_query_param("status", status)
        .with_optional_query_param("harbor_id", harbor_id)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Every item of [`Self::list`], fetching further pages on demand.
    /// [`pages`](crate::api::Paginator::pages) walks the pages instead.
    pub fn list_iter(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<PipelinesListOptions>>,
    ) -> crate::api::Paginator<crate::models::PipelinesPage, crate::models::PipelineResponseData>
    {
        static WALK: crate::api::pagination::Walk<PipelinesListOptions> =
            crate::api::pagination::Walk::Page {
                first: 0,
                get: |options| options.page,
                set: |options, position| options.page = Some(position),
            };
        let this = self.clone();
        let call = move |options: PipelinesListOptions| this.list(organization_id.clone(), options);
        crate::api::Paginator::new(
            options.into().unwrap_or_default(),
            WALK,
            crate::api::pages::PIPELINES_LIST,
            call,
        )
    }

    /// `GET /api/v1/organizations/{organization_id}/pipelines/stats`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn get_pipelines_stats(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<PipelinesGetPipelinesStatsOptions>>,
    ) -> crate::api::Call<crate::models::PipelinesStats> {
        let PipelinesGetPipelinesStatsOptions { harbor_id } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/pipelines/stats",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_optional_query_param("harbor_id", harbor_id)
        .with_options(&self.options)
        .json(&self.cfg)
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
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_body_param(test_imap_connection_request)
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
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("pipeline_id", &pipeline_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn delete(
        &self,
        organization_id: uuid::Uuid,
        pipeline_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("pipeline_id", &pipeline_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `PATCH /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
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
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("pipeline_id", &pipeline_id, "simple", false)
        .with_body_param(update_pipeline_request)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// Update a SharePoint or GDrive connector's settings - site/library/folder,
    /// service-account/tenant credential, destination bucket/prefix, schedule -
    /// without recreating the pipeline. See `UpdatePipelineConfigRequest`'s own
    /// doc comment for what stays fixed (name, harbor, extraction) and why.
    ///
    /// `PUT /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/config`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 500).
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
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("pipeline_id", &pipeline_id, "simple", false)
        .with_body_param(update_pipeline_config_request)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// Re-resolves S3 credentials for every S3 connection in the pipeline CRD and
    /// patches the CRD `spec.pipelineConfig.raw`. Intended to be called after an
    /// org has migrated off a legacy DataDock to the shared per-Org RGW (#2228) so
    /// scheduled pipeline runs pick up the new credentials without operator
    /// recreating the pipeline.
    ///
    /// Returns:
    /// - `200` with the per-connection backing sources on success
    /// - `404` if neither the DB row nor the CRD for the pipeline exists
    /// - `409` if the pipeline currently has a run in `Running` status — swapping
    ///    creds out from under a running task would corrupt the in-flight transfer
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
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("pipeline_id", &pipeline_id, "simple", false)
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
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("pipeline_id", &pipeline_id, "simple", false)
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
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn resume(
        &self,
        organization_id: uuid::Uuid,
        pipeline_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/resume",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("pipeline_id", &pipeline_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn list_runs(
        &self,
        organization_id: uuid::Uuid,
        pipeline_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ListRunsResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("pipeline_id", &pipeline_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs/{run_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn retrieve_run(
        &self,
        organization_id: uuid::Uuid,
        pipeline_id: uuid::Uuid,
        run_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::GetRunResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs/{run_id}",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("pipeline_id", &pipeline_id, "simple", false)
        .with_styled_path_param("run_id", &run_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// List the logs of one pipeline run, newest first.
    ///
    /// Scoped to the pod that executed the run, so the `pod` query parameter is
    /// accepted (the shared logs parameter set) but **ignored** — the run already
    /// pins exactly one pod. `search`, `level`, `container`, `stream` and `limit`
    /// all apply. The query window defaults to the run's own span, so no `range`
    /// or `start`/`end` is needed to read an old run; supplying both `start` and
    /// `end` overrides it.
    ///
    /// `GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs/{run_id}/logs`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 500).
    pub fn list_run_logs(
        &self,
        organization_id: uuid::Uuid,
        pipeline_id: uuid::Uuid,
        run_id: uuid::Uuid,
        options: impl Into<Option<PipelinesListRunLogsOptions>>,
    ) -> crate::api::Call<crate::models::ResourceLogsResponse> {
        let PipelinesListRunLogsOptions {
            range,
            search,
            search_mode,
            pod,
            container,
            stream,
            level,
            start,
            end,
            limit,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs/{run_id}/logs",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("pipeline_id", &pipeline_id, "simple", false)
        .with_styled_path_param("run_id", &run_id, "simple", false)
        .with_optional_query_param("range", range)
        .with_optional_query_param("search", search)
        .with_optional_query_param("search_mode", search_mode)
        .with_optional_query_param("pod", pod)
        .with_optional_query_param("container", container)
        .with_optional_query_param("stream", stream)
        .with_optional_query_param("level", level)
        .with_optional_query_param("start", start)
        .with_optional_query_param("end", end)
        .with_optional_query_param("limit", limit)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/stats`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn get_pipeline_stats(
        &self,
        organization_id: uuid::Uuid,
        pipeline_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::PipelineStats> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/stats",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("pipeline_id", &pipeline_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/suspend`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn suspend(
        &self,
        organization_id: uuid::Uuid,
        pipeline_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/suspend",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("pipeline_id", &pipeline_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `POST /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/trigger`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 409, 500).
    pub fn trigger(
        &self,
        organization_id: uuid::Uuid,
        pipeline_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/trigger",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("pipeline_id", &pipeline_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `GET /api/v1/refs/count`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn count_refs(
        &self,
        count_ref_request: crate::models::CountRefRequest,
    ) -> crate::api::Call<String> {
        crate::request::Request::new(http::Method::GET, "/api/v1/refs/count")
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
    /// On the external router the batch must name exactly one pipeline and must not be
    /// empty — that is the resource the request is authorized against — and a body that
    /// breaks either rule answers 422 without reaching the authorization decision.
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

    /// Creates a pipeline CRD using the new V2 API with discriminated union
    ///
    /// `POST /api/v2/pipelines`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 422, 500).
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
