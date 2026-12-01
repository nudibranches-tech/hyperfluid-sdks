// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`MonitoringHarborsGithubRunners::list_egress_flows`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct MonitoringHarborsGithubRunnersListEgressFlowsOptions {
    /// Lookback window in seconds. Default 900 (15 min), clamped to
    /// [`MAX_SINCE_SECS`].
    pub since_secs: Option<i64>,
    /// `all` (default) | `forwarded` | `dropped`. Any other value is a 400.
    pub verdict: Option<String>,
}

impl MonitoringHarborsGithubRunnersListEgressFlowsOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            since_secs: None,
            verdict: None,
        }
    }

    /// Sets the `since_secs` query parameter.
    #[must_use]
    pub fn since_secs(mut self, since_secs: impl Into<i64>) -> Self {
        self.since_secs = Some(since_secs.into());
        self
    }

    /// Sets the `since_secs` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_since_secs(mut self, since_secs: Option<i64>) -> Self {
        self.since_secs = since_secs;
        self
    }

    /// Sets the `verdict` query parameter.
    #[must_use]
    pub fn verdict(mut self, verdict: impl Into<String>) -> Self {
        self.verdict = Some(verdict.into());
        self
    }

    /// Sets the `verdict` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_verdict(mut self, verdict: Option<String>) -> Self {
        self.verdict = verdict;
        self
    }
}

/// Query and header parameters of [`MonitoringHarborsGithubRunners::list_logs`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct MonitoringHarborsGithubRunnersListLogsOptions {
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
    /// Optional custom window start (unix epoch SECONDS, 1970 to the year
    /// 3000). When BOTH `start` and `end` are provided they define the query
    /// window and `range` is ignored; otherwise `range` applies. The effective
    /// (possibly org-retention-clamped) window is echoed back in the response
    /// `start`/`end` fields.
    pub start: Option<i64>,
    /// Optional custom window end (unix epoch SECONDS). See `start`. The window
    /// is fitted: read up to now, to its newest 30 days, at least a minute.
    pub end: Option<i64>,
    /// Maximum number of entries to return (clamped to 1..=1000, default 500).
    pub limit: Option<i32>,
    /// Which parts of the answer to compute: `all` (default), `entries` (one
    /// query; `sources` and `histogram` are empty and `skipped`) or `facets`
    /// (the two facet queries; `entries` is empty and `skipped`). The answer's
    /// `parts` field says what each part holds (ADR-0064 §4.1).
    pub include: Option<LogsInclude>,
}

impl MonitoringHarborsGithubRunnersListLogsOptions {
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
            include: None,
        }
    }

    /// Sets the `range` query parameter.
    #[must_use]
    pub fn range(mut self, range: impl Into<MetricsRange>) -> Self {
        self.range = Some(range.into());
        self
    }

    /// Sets the `range` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_range(mut self, range: Option<MetricsRange>) -> Self {
        self.range = range;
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

    /// Sets the `search_mode` query parameter.
    #[must_use]
    pub fn search_mode(mut self, search_mode: impl Into<SearchMode>) -> Self {
        self.search_mode = Some(search_mode.into());
        self
    }

    /// Sets the `search_mode` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_search_mode(mut self, search_mode: Option<SearchMode>) -> Self {
        self.search_mode = search_mode;
        self
    }

    /// Sets the `pod` query parameter.
    #[must_use]
    pub fn pod(mut self, pod: impl Into<String>) -> Self {
        self.pod = Some(pod.into());
        self
    }

    /// Sets the `pod` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_pod(mut self, pod: Option<String>) -> Self {
        self.pod = pod;
        self
    }

    /// Sets the `container` query parameter.
    #[must_use]
    pub fn container(mut self, container: impl Into<String>) -> Self {
        self.container = Some(container.into());
        self
    }

    /// Sets the `container` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_container(mut self, container: Option<String>) -> Self {
        self.container = container;
        self
    }

    /// Sets the `stream` query parameter.
    #[must_use]
    pub fn stream(mut self, stream: impl Into<LogStream>) -> Self {
        self.stream = Some(stream.into());
        self
    }

    /// Sets the `stream` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_stream(mut self, stream: Option<LogStream>) -> Self {
        self.stream = stream;
        self
    }

    /// Sets the `level` query parameter.
    #[must_use]
    pub fn level(mut self, level: impl Into<LogLevel>) -> Self {
        self.level = Some(level.into());
        self
    }

    /// Sets the `level` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_level(mut self, level: Option<LogLevel>) -> Self {
        self.level = level;
        self
    }

    /// Sets the `start` query parameter.
    #[must_use]
    pub fn start(mut self, start: impl Into<i64>) -> Self {
        self.start = Some(start.into());
        self
    }

    /// Sets the `start` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_start(mut self, start: Option<i64>) -> Self {
        self.start = start;
        self
    }

    /// Sets the `end` query parameter.
    #[must_use]
    pub fn end(mut self, end: impl Into<i64>) -> Self {
        self.end = Some(end.into());
        self
    }

    /// Sets the `end` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_end(mut self, end: Option<i64>) -> Self {
        self.end = end;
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

    /// Sets the `include` query parameter.
    #[must_use]
    pub fn include(mut self, include: impl Into<LogsInclude>) -> Self {
        self.include = Some(include.into());
        self
    }

    /// Sets the `include` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_include(mut self, include: Option<LogsInclude>) -> Self {
        self.include = include;
        self
    }
}

/// Query and header parameters of [`MonitoringHarborsGithubRunners::list_metrics`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct MonitoringHarborsGithubRunnersListMetricsOptions {
    /// Trailing window ending now (default `1h`). Not combined with `from`/`to`.
    pub range: Option<MetricsRange>,
    /// Start of an explicit window, RFC 3339. Given with `to`.
    pub from: Option<chrono::DateTime<chrono::Utc>>,
    /// End of an explicit window, RFC 3339, after `from`. The window is fitted
    /// (read up to now, its newest 30 days, at least one step) and echoed.
    pub to: Option<chrono::DateTime<chrono::Utc>>,
}

impl MonitoringHarborsGithubRunnersListMetricsOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            range: None,
            from: None,
            to: None,
        }
    }

    /// Sets the `range` query parameter.
    #[must_use]
    pub fn range(mut self, range: impl Into<MetricsRange>) -> Self {
        self.range = Some(range.into());
        self
    }

    /// Sets the `range` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_range(mut self, range: Option<MetricsRange>) -> Self {
        self.range = range;
        self
    }

    /// Sets the `from` query parameter.
    #[must_use]
    pub fn from(mut self, from: impl Into<chrono::DateTime<chrono::Utc>>) -> Self {
        self.from = Some(from.into());
        self
    }

    /// Sets the `from` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_from(mut self, from: Option<chrono::DateTime<chrono::Utc>>) -> Self {
        self.from = from;
        self
    }

    /// Sets the `to` query parameter.
    #[must_use]
    pub fn to(mut self, to: impl Into<chrono::DateTime<chrono::Utc>>) -> Self {
        self.to = Some(to.into());
        self
    }

    /// Sets the `to` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_to(mut self, to: Option<chrono::DateTime<chrono::Utc>>) -> Self {
        self.to = to;
        self
    }
}

/// The monitoring harbors github runners API, from
/// [`MonitoringHarbors::github_runners`](crate::api::MonitoringHarbors::github_runners).
#[derive(Clone)]
pub struct MonitoringHarborsGithubRunners {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for MonitoringHarborsGithubRunners {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("MonitoringHarborsGithubRunners")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl MonitoringHarborsGithubRunners {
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

    /// Get aggregated egress flows for one CI Farm runner pool.
    ///
    /// The `dropped` rows are the product point: a runner runs behind a
    /// default-deny egress policy, and a destination that is not allow-listed does
    /// not fail fast — DNS resolves, the TCP connect blackholes, and the workflow
    /// step burns its connect timeout (five minutes per attempt) before saying
    /// anything useful. This endpoint is how that becomes visible, and a `fqdn`
    /// row is directly actionable: adding it to the pool's `extra_egress_fqdns`
    /// (`PATCH` on the pool) re-renders the CiliumNetworkPolicy.
    ///
    /// A pool that has not run anything yet answers **200 with an empty list** —
    /// there is simply nothing in the relay's window for it.
    ///
    /// `GET /api/v1/organizations/{organization_id}/monitoring/harbors/{harbor_id}/github-runners/{name}/egress-flows`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 401, 403, 404, 500).
    pub fn list_egress_flows(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        name: &str,
        options: impl Into<Option<MonitoringHarborsGithubRunnersListEgressFlowsOptions>>,
    ) -> crate::api::Call<crate::models::GithubRunnerPoolEgressFlowsResponse> {
        let MonitoringHarborsGithubRunnersListEgressFlowsOptions {
            since_secs,
            verdict,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/monitoring/harbors/{harbor_id}/github-runners/{name}/egress-flows")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_path_param("name", name)
            .with_optional_query_param("since_secs", since_secs)
            .with_optional_query_param("verdict", verdict)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Get logs for one CI Farm runner pool.
    ///
    /// Scoped to the pool, not to its namespace: the log filter matches the
    /// `hyperfluid.io/github-runner` pod label, so a sibling pool sharing the
    /// namespace contributes nothing.
    ///
    /// Same provisioning rule as the metrics sibling — a pool whose runners have
    /// not started yet answers **200 with an empty entry list** rather than 404, so
    /// the logs tab renders its empty state while the pool provisions.
    ///
    /// `GET /api/v1/organizations/{organization_id}/monitoring/harbors/{harbor_id}/github-runners/{name}/logs`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 401, 403, 404, 500, 503, 504).
    pub fn list_logs(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        name: &str,
        options: impl Into<Option<MonitoringHarborsGithubRunnersListLogsOptions>>,
    ) -> crate::api::Call<crate::models::ResourceLogsResponse> {
        let MonitoringHarborsGithubRunnersListLogsOptions {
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
            include,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/monitoring/harbors/{harbor_id}/github-runners/{name}/logs")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_path_param("name", name)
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
            .with_optional_query_param("include", include)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Get metrics for one CI Farm runner pool.
    ///
    /// A pool that exists but is still provisioning answers **200 with every panel
    /// present and each `series` empty**, not 404 and not 500: the panel grid is
    /// rendered from the catalog, so an empty chart grid is the honest rendering
    /// of "no data yet" and it is the same grid that fills in once ARC's listener
    /// comes online. A pool that does not exist, or belongs to another harbor or
    /// another organization, is a 404.
    ///
    /// `GET /api/v1/organizations/{organization_id}/monitoring/harbors/{harbor_id}/github-runners/{name}/metrics`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 401, 403, 404, 500).
    pub fn list_metrics(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        name: &str,
        options: impl Into<Option<MonitoringHarborsGithubRunnersListMetricsOptions>>,
    ) -> crate::api::Call<crate::models::ResourceMetricsResponse> {
        let MonitoringHarborsGithubRunnersListMetricsOptions { range, from, to } =
            options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/monitoring/harbors/{harbor_id}/github-runners/{name}/metrics")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("harbor_id", harbor_id, "simple", false)
            .with_path_param("name", name)
            .with_optional_query_param("range", range)
            .with_optional_query_param("from", from)
            .with_optional_query_param("to", to)
            .with_options(&self.options)
        .json(&self.cfg)
    }
}
