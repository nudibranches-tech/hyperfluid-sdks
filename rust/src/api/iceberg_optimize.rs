// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]
#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`IcebergOptimize::list_data_container_optimize_history`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct IcebergOptimizeListDataContainerOptimizeHistoryOptions {
    /// The `limit` query parameter.
    pub limit: Option<i64>,
    /// The `offset` query parameter.
    pub offset: Option<i64>,
}

impl IcebergOptimizeListDataContainerOptimizeHistoryOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            limit: None,
            offset: None,
        }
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

/// Query and header parameters of [`IcebergOptimize::list_data_container_optimize_run_logs`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct IcebergOptimizeListDataContainerOptimizeRunLogsOptions {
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

impl IcebergOptimizeListDataContainerOptimizeRunLogsOptions {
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

/// The iceberg optimize API, from the client's
/// [`iceberg_optimize`](crate::api::Hyperfluid::iceberg_optimize).
#[derive(Clone)]
pub struct IcebergOptimize {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for IcebergOptimize {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("IcebergOptimize")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl IcebergOptimize {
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

    /// The runner announcing itself before it touches a table.
    ///
    /// This is what makes a SCHEDULED run visible: nothing else creates a row for
    /// it. It also hands the runner back the snapshot each table was left at by the
    /// last successful run, which is what `skip_unchanged` compares against.
    ///
    /// `POST /api/internal/iceberg-optimize/{optimize_name}/runs`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn create_run(
        &self,
        optimize_name: &str,
        register_optimize_run_request: crate::models::RegisterOptimizeRunRequest,
    ) -> crate::api::Call<crate::models::RegisterOptimizeRunResponse> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/internal/iceberg-optimize/{optimize_name}/runs",
        )
        .with_path_param("optimize_name", optimize_name)
        .with_body_param(register_optimize_run_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// A runner report for ONE run.
    ///
    /// Writes are ignored once the row is terminal, so a pod that comes back after
    /// the reaper settled its run cannot rewrite the outcome. That case answers 200
    /// with `updated: false` rather than an error: the runner has nothing to retry.
    ///
    /// `PATCH /api/internal/iceberg-optimize/{optimize_name}/runs/{run_id}/status`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn update_run_status(
        &self,
        optimize_name: &str,
        run_id: uuid::Uuid,
        update_optimize_run_status_request: crate::models::UpdateOptimizeRunStatusRequest,
    ) -> crate::api::Call<crate::models::OptimizeStatusAck> {
        crate::request::Request::new(
            http::Method::PATCH,
            "/api/internal/iceberg-optimize/{optimize_name}/runs/{run_id}/status",
        )
        .with_path_param("optimize_name", optimize_name)
        .with_styled_path_param("run_id", &run_id, "simple", false)
        .with_body_param(update_optimize_run_status_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// DEPRECATED — the run-less callback a pre-registration runner sends.
    ///
    /// Kept only so a Job already in flight across an upgrade can still report
    /// instead of being reaped. It resolves to the newest run of this config that
    /// is still `running`, and does nothing when there is none — which is the
    /// honest answer: without a run id there is no row such a report belongs to.
    /// Delete once no cluster runs an optimizer image older than the registration
    /// endpoint.
    ///
    /// `PATCH /api/internal/iceberg-optimize/{optimize_name}/status`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 500).
    pub fn update_status(
        &self,
        optimize_name: &str,
        update_optimize_run_status_request: crate::models::UpdateOptimizeRunStatusRequest,
    ) -> crate::api::Call<crate::models::OptimizeStatusAck> {
        crate::request::Request::new(
            http::Method::PATCH,
            "/api/internal/iceberg-optimize/{optimize_name}/status",
        )
        .with_path_param("optimize_name", optimize_name)
        .with_body_param(update_optimize_run_status_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/data-containers/{data_container_id}/optimize`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve_data_container_optimize(
        &self,
        data_container_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::IcebergOptimizeConfig> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/data-containers/{data_container_id}/optimize",
        )
        .with_styled_path_param("data_container_id", &data_container_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `PUT /api/v1/data-containers/{data_container_id}/optimize`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 500).
    pub fn update_data_container_optimize(
        &self,
        data_container_id: uuid::Uuid,
        upsert_optimize_config_request: crate::models::UpsertOptimizeConfigRequest,
    ) -> crate::api::Call<crate::models::IcebergOptimizeConfig> {
        crate::request::Request::new(
            http::Method::PUT,
            "/api/v1/data-containers/{data_container_id}/optimize",
        )
        .with_styled_path_param("data_container_id", &data_container_id, "simple", false)
        .with_body_param(upsert_optimize_config_request)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `DELETE /api/v1/data-containers/{data_container_id}/optimize`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 500).
    pub fn delete_data_container_optimize(
        &self,
        data_container_id: uuid::Uuid,
    ) -> crate::api::Call<()> {
        crate::request::Request::new(
            http::Method::DELETE,
            "/api/v1/data-containers/{data_container_id}/optimize",
        )
        .with_styled_path_param("data_container_id", &data_container_id, "simple", false)
        .with_options(&self.options)
        .empty(&self.cfg)
    }

    /// `GET /api/v1/data-containers/{data_container_id}/optimize/history`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn list_data_container_optimize_history(
        &self,
        data_container_id: uuid::Uuid,
        options: impl Into<Option<IcebergOptimizeListDataContainerOptimizeHistoryOptions>>,
    ) -> crate::api::Call<Vec<crate::models::IcebergOptimizeRun>> {
        let IcebergOptimizeListDataContainerOptimizeHistoryOptions { limit, offset } =
            options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/data-containers/{data_container_id}/optimize/history",
        )
        .with_styled_path_param("data_container_id", &data_container_id, "simple", false)
        .with_optional_query_param("limit", limit)
        .with_optional_query_param("offset", offset)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `GET /api/v1/data-containers/{data_container_id}/optimize/runs/{run_id}`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve_data_container_optimize_run(
        &self,
        data_container_id: uuid::Uuid,
        run_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::IcebergOptimizeRun> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/data-containers/{data_container_id}/optimize/runs/{run_id}",
        )
        .with_styled_path_param("data_container_id", &data_container_id, "simple", false)
        .with_styled_path_param("run_id", &run_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// The logs of one maintenance run, read from the collected pod stream
    /// (ADR-0020), newest first.
    ///
    /// A run is exactly one pod, whose name it recorded when it registered, so this
    /// route resolves `run → pod` and hands off to `MonitoringService::resource_logs`
    /// like every other `/logs` route. The `pod` query parameter is accepted (the
    /// shared logs parameter set) but ignored — the run already pins one pod.
    ///
    /// The query window defaults to the run's own span, so no `range` or
    /// `start`/`end` is needed to read an old run; supplying both overrides it.
    ///
    /// `GET /api/v1/data-containers/{data_container_id}/optimize/runs/{run_id}/logs`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 500).
    pub fn list_data_container_optimize_run_logs(
        &self,
        data_container_id: uuid::Uuid,
        run_id: uuid::Uuid,
        options: impl Into<Option<IcebergOptimizeListDataContainerOptimizeRunLogsOptions>>,
    ) -> crate::api::Call<crate::models::ResourceLogsResponse> {
        let IcebergOptimizeListDataContainerOptimizeRunLogsOptions {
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
            "/api/v1/data-containers/{data_container_id}/optimize/runs/{run_id}/logs",
        )
        .with_styled_path_param("data_container_id", &data_container_id, "simple", false)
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

    /// Rolling outcome of this catalog's maintenance.
    ///
    /// Read from the runs the console recorded, not from the metrics store: the
    /// runner is a batch pod that is gone by the time anyone looks, so what it did
    /// is reported to us and kept rather than scraped.
    ///
    /// `GET /api/v1/data-containers/{data_container_id}/optimize/summary`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404).
    pub fn retrieve_data_container_optimize_summary(
        &self,
        data_container_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::IcebergOptimizeSummary> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/data-containers/{data_container_id}/optimize/summary",
        )
        .with_styled_path_param("data_container_id", &data_container_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// `POST /api/v1/data-containers/{data_container_id}/optimize/trigger`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (403, 404, 409).
    pub fn optimize_trigger_data_container(
        &self,
        data_container_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::IcebergOptimizeRun> {
        crate::request::Request::new(
            http::Method::POST,
            "/api/v1/data-containers/{data_container_id}/optimize/trigger",
        )
        .with_styled_path_param("data_container_id", &data_container_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
