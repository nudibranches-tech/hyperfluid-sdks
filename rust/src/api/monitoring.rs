// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]
#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`Monitoring::list_ai_agent_metrics`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct MonitoringListAiAgentMetricsOptions {
    /// The `range` query parameter.
    pub range: Option<MetricsRange>,
}

impl MonitoringListAiAgentMetricsOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { range: None }
    }

    /// Sets the `range` query parameter.
    #[must_use]
    pub fn range(mut self, range: impl Into<MetricsRange>) -> Self {
        self.range = Some(range.into());
        self
    }
}

/// Query and header parameters of [`Monitoring::list_airflow_logs`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct MonitoringListAirflowLogsOptions {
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

impl MonitoringListAirflowLogsOptions {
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

/// Query and header parameters of [`Monitoring::list_bifrost_events`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct MonitoringListBifrostEventsOptions {
    /// The `range` query parameter.
    pub range: Option<MetricsRange>,
    /// Free-text search, matched case-insensitively as a substring against
    /// the raw event line (fingerprint/table/principal — whichever field the
    /// term appears in).
    pub search: Option<String>,
    /// The `protocol` query parameter.
    pub protocol: Option<BifrostProtocol>,
    /// The `status` query parameter.
    pub status: Option<BifrostEventStatus>,
    /// Opaque pagination cursor from a previous page's `next_cursor`. Absent
    /// for the first page.
    pub cursor: Option<String>,
    /// Page size, clamped to 1..=500 (default 100).
    pub limit: Option<i32>,
}

impl MonitoringListBifrostEventsOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self {
            range: None,
            search: None,
            protocol: None,
            status: None,
            cursor: None,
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

    /// Sets the `protocol` query parameter.
    #[must_use]
    pub fn protocol(mut self, protocol: impl Into<BifrostProtocol>) -> Self {
        self.protocol = Some(protocol.into());
        self
    }

    /// Sets the `status` query parameter.
    #[must_use]
    pub fn status(mut self, status: impl Into<BifrostEventStatus>) -> Self {
        self.status = Some(status.into());
        self
    }

    /// Sets the `cursor` query parameter.
    #[must_use]
    pub fn cursor(mut self, cursor: impl Into<String>) -> Self {
        self.cursor = Some(cursor.into());
        self
    }

    /// Sets the `limit` query parameter.
    #[must_use]
    pub fn limit(mut self, limit: impl Into<i32>) -> Self {
        self.limit = Some(limit.into());
        self
    }
}

/// Query and header parameters of [`Monitoring::retrieve_bifrost_overview`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct MonitoringRetrieveBifrostOverviewOptions {
    /// The `range` query parameter.
    pub range: Option<MetricsRange>,
}

impl MonitoringRetrieveBifrostOverviewOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { range: None }
    }

    /// Sets the `range` query parameter.
    #[must_use]
    pub fn range(mut self, range: impl Into<MetricsRange>) -> Self {
        self.range = Some(range.into());
        self
    }
}

/// Query and header parameters of [`Monitoring::list_bifrost_timeseries`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct MonitoringListBifrostTimeseriesOptions {
    /// The `range` query parameter.
    pub range: Option<MetricsRange>,
    /// The `metric` query parameter.
    pub metric: TimeseriesMetric,
}

impl MonitoringListBifrostTimeseriesOptions {
    /// Options with the required parameters set.
    #[must_use]
    pub fn new(metric: impl Into<TimeseriesMetric>) -> Self {
        Self {
            range: None,
            metric: metric.into(),
        }
    }

    /// Sets the `range` query parameter.
    #[must_use]
    pub fn range(mut self, range: impl Into<MetricsRange>) -> Self {
        self.range = Some(range.into());
        self
    }
}

/// Query and header parameters of [`Monitoring::retrieve_bifrost_top`], built
/// with the required ones by [`new`](Self::new).
#[derive(Clone, Debug)]
#[non_exhaustive]
pub struct MonitoringRetrieveBifrostTopOptions {
    /// The `range` query parameter.
    pub range: Option<MetricsRange>,
    /// The `dimension` query parameter.
    pub dimension: TopDimension,
}

impl MonitoringRetrieveBifrostTopOptions {
    /// Options with the required parameters set.
    #[must_use]
    pub fn new(dimension: impl Into<TopDimension>) -> Self {
        Self {
            range: None,
            dimension: dimension.into(),
        }
    }

    /// Sets the `range` query parameter.
    #[must_use]
    pub fn range(mut self, range: impl Into<MetricsRange>) -> Self {
        self.range = Some(range.into());
        self
    }
}

/// Query and header parameters of [`Monitoring::list_compute_dock_logs`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct MonitoringListComputeDockLogsOptions {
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

impl MonitoringListComputeDockLogsOptions {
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

/// Query and header parameters of [`Monitoring::list_compute_dock_metrics`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct MonitoringListComputeDockMetricsOptions {
    /// The `range` query parameter.
    pub range: Option<MetricsRange>,
}

impl MonitoringListComputeDockMetricsOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { range: None }
    }

    /// Sets the `range` query parameter.
    #[must_use]
    pub fn range(mut self, range: impl Into<MetricsRange>) -> Self {
        self.range = Some(range.into());
        self
    }
}

/// Query and header parameters of [`Monitoring::list_container_app_custom_metrics_names`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct MonitoringListContainerAppCustomMetricsNamesOptions {
    /// The `range` query parameter.
    pub range: Option<MetricsRange>,
}

impl MonitoringListContainerAppCustomMetricsNamesOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { range: None }
    }

    /// Sets the `range` query parameter.
    #[must_use]
    pub fn range(mut self, range: impl Into<MetricsRange>) -> Self {
        self.range = Some(range.into());
        self
    }
}

/// Query and header parameters of [`Monitoring::list_container_app_logs`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct MonitoringListContainerAppLogsOptions {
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

impl MonitoringListContainerAppLogsOptions {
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

/// Query and header parameters of [`Monitoring::list_container_app_metrics`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct MonitoringListContainerAppMetricsOptions {
    /// The `range` query parameter.
    pub range: Option<MetricsRange>,
}

impl MonitoringListContainerAppMetricsOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { range: None }
    }

    /// Sets the `range` query parameter.
    #[must_use]
    pub fn range(mut self, range: impl Into<MetricsRange>) -> Self {
        self.range = Some(range.into());
        self
    }
}

/// Query and header parameters of [`Monitoring::list_data_dock_logs`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct MonitoringListDataDockLogsOptions {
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

impl MonitoringListDataDockLogsOptions {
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

/// Query and header parameters of [`Monitoring::list_data_dock_metrics`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct MonitoringListDataDockMetricsOptions {
    /// The `range` query parameter.
    pub range: Option<MetricsRange>,
}

impl MonitoringListDataDockMetricsOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { range: None }
    }

    /// Sets the `range` query parameter.
    #[must_use]
    pub fn range(mut self, range: impl Into<MetricsRange>) -> Self {
        self.range = Some(range.into());
        self
    }
}

/// Query and header parameters of [`Monitoring::list_dev_workstation_logs`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct MonitoringListDevWorkstationLogsOptions {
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

impl MonitoringListDevWorkstationLogsOptions {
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

/// Query and header parameters of [`Monitoring::list_dev_workstation_metrics`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct MonitoringListDevWorkstationMetricsOptions {
    /// The `range` query parameter.
    pub range: Option<MetricsRange>,
}

impl MonitoringListDevWorkstationMetricsOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { range: None }
    }

    /// Sets the `range` query parameter.
    #[must_use]
    pub fn range(mut self, range: impl Into<MetricsRange>) -> Self {
        self.range = Some(range.into());
        self
    }
}

/// Query and header parameters of [`Monitoring::list_harbor_github_runner_egress_flows`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct MonitoringListHarborGithubRunnerEgressFlowsOptions {
    /// Lookback window in seconds. Default 900 (15 min), clamped to
    /// [`MAX_SINCE_SECS`].
    pub since_secs: Option<i64>,
    /// `all` (default) | `forwarded` | `dropped`. Any other value is a 400.
    pub verdict: Option<String>,
}

impl MonitoringListHarborGithubRunnerEgressFlowsOptions {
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

    /// Sets the `verdict` query parameter.
    #[must_use]
    pub fn verdict(mut self, verdict: impl Into<String>) -> Self {
        self.verdict = Some(verdict.into());
        self
    }
}

/// Query and header parameters of [`Monitoring::list_harbor_github_runner_logs`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct MonitoringListHarborGithubRunnerLogsOptions {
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

impl MonitoringListHarborGithubRunnerLogsOptions {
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

/// Query and header parameters of [`Monitoring::list_harbor_github_runner_metrics`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct MonitoringListHarborGithubRunnerMetricsOptions {
    /// The `range` query parameter.
    pub range: Option<MetricsRange>,
}

impl MonitoringListHarborGithubRunnerMetricsOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { range: None }
    }

    /// Sets the `range` query parameter.
    #[must_use]
    pub fn range(mut self, range: impl Into<MetricsRange>) -> Self {
        self.range = Some(range.into());
        self
    }
}

/// Query and header parameters of [`Monitoring::list_hf_key_value_cach_logs`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct MonitoringListHfKeyValueCachLogsOptions {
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

impl MonitoringListHfKeyValueCachLogsOptions {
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

/// Query and header parameters of [`Monitoring::list_hf_key_value_cach_metrics`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct MonitoringListHfKeyValueCachMetricsOptions {
    /// The `range` query parameter.
    pub range: Option<MetricsRange>,
}

impl MonitoringListHfKeyValueCachMetricsOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { range: None }
    }

    /// Sets the `range` query parameter.
    #[must_use]
    pub fn range(mut self, range: impl Into<MetricsRange>) -> Self {
        self.range = Some(range.into());
        self
    }
}

/// Query and header parameters of [`Monitoring::list_kafka_service_logs`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct MonitoringListKafkaServiceLogsOptions {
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

impl MonitoringListKafkaServiceLogsOptions {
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

/// Query and header parameters of [`Monitoring::list_kafka_service_metrics`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct MonitoringListKafkaServiceMetricsOptions {
    /// The `range` query parameter.
    pub range: Option<MetricsRange>,
}

impl MonitoringListKafkaServiceMetricsOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { range: None }
    }

    /// Sets the `range` query parameter.
    #[must_use]
    pub fn range(mut self, range: impl Into<MetricsRange>) -> Self {
        self.range = Some(range.into());
        self
    }
}

/// Query and header parameters of [`Monitoring::list_logs`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct MonitoringListLogsOptions {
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

impl MonitoringListLogsOptions {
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

/// Query and header parameters of [`Monitoring::list_managed_postgresql_logs`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct MonitoringListManagedPostgresqlLogsOptions {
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

impl MonitoringListManagedPostgresqlLogsOptions {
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

/// Query and header parameters of [`Monitoring::list_managed_postgresql_metrics`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct MonitoringListManagedPostgresqlMetricsOptions {
    /// The `range` query parameter.
    pub range: Option<MetricsRange>,
}

impl MonitoringListManagedPostgresqlMetricsOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { range: None }
    }

    /// Sets the `range` query parameter.
    #[must_use]
    pub fn range(mut self, range: impl Into<MetricsRange>) -> Self {
        self.range = Some(range.into());
        self
    }
}

/// Query and header parameters of [`Monitoring::list_model_serving_logs`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct MonitoringListModelServingLogsOptions {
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

impl MonitoringListModelServingLogsOptions {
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

/// Query and header parameters of [`Monitoring::list_model_serving_metrics`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct MonitoringListModelServingMetricsOptions {
    /// The `range` query parameter.
    pub range: Option<MetricsRange>,
}

impl MonitoringListModelServingMetricsOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { range: None }
    }

    /// Sets the `range` query parameter.
    #[must_use]
    pub fn range(mut self, range: impl Into<MetricsRange>) -> Self {
        self.range = Some(range.into());
        self
    }
}

/// Query and header parameters of [`Monitoring::list_nextflow_run_logs`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct MonitoringListNextflowRunLogsOptions {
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
    /// Only the pods of this role: `head` (the `nextflow run` console output),
    /// `task` or `cleanup`. Omitted: every pod of the run.
    pub role: Option<NextflowPodRole>,
}

impl MonitoringListNextflowRunLogsOptions {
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
            role: None,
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

    /// Sets the `role` query parameter.
    #[must_use]
    pub fn role(mut self, role: impl Into<NextflowPodRole>) -> Self {
        self.role = Some(role.into());
        self
    }
}

/// Query and header parameters of [`Monitoring::retrieve_overview`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct MonitoringRetrieveOverviewOptions {
    /// The `range` query parameter.
    pub range: Option<MetricsRange>,
}

impl MonitoringRetrieveOverviewOptions {
    /// Options with no parameter set.
    #[must_use]
    pub fn new() -> Self {
        Self { range: None }
    }

    /// Sets the `range` query parameter.
    #[must_use]
    pub fn range(mut self, range: impl Into<MetricsRange>) -> Self {
        self.range = Some(range.into());
        self
    }
}

/// The monitoring API, from the client's
/// [`monitoring`](crate::api::Hyperfluid::monitoring).
#[derive(Clone)]
pub struct Monitoring {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for Monitoring {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("Monitoring")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl Monitoring {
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

    /// Get metrics for an AI agent — the routing pod and every capability it dispatches to.
    ///
    /// One target covering several pods on purpose: an agent is a routing pod plus one per
    /// capability, and a dashboard showing only the router would describe the part that does
    /// the least. The series are named after the agent and its capabilities rather than after
    /// pods, so the legend reads like the Capabilities tab.
    ///
    /// There is deliberately no matching `/logs` route: an agent's log lines carry the tool
    /// names, dispatch decisions and preamble fragments that are our machinery rather than
    /// anything the person who owns the agent can act on.
    ///
    /// `GET /api/v1/organizations/{organization_id}/monitoring/ai-agents/{agent_id}/metrics`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (401, 403, 404).
    pub fn list_ai_agent_metrics(
        &self,
        organization_id: uuid::Uuid,
        agent_id: uuid::Uuid,
        options: impl Into<Option<MonitoringListAiAgentMetricsOptions>>,
    ) -> crate::api::Call<crate::models::ResourceMetricsResponse> {
        let MonitoringListAiAgentMetricsOptions { range } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/monitoring/ai-agents/{agent_id}/metrics",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("agent_id", &agent_id, "simple", false)
        .with_optional_query_param("range", range)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Get historical logs for an Airflow environment's component pods
    /// (api-server/scheduler/dag-processor/triggerer/db-migrate). Task pods are
    /// out of scope — see `MonitoringTarget::AirflowEnvironment`.
    ///
    /// `GET /api/v1/organizations/{organization_id}/monitoring/airflows/{instance_id}/logs`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (401, 403, 404).
    pub fn list_airflow_logs(
        &self,
        organization_id: uuid::Uuid,
        instance_id: uuid::Uuid,
        options: impl Into<Option<MonitoringListAirflowLogsOptions>>,
    ) -> crate::api::Call<crate::models::ResourceLogsResponse> {
        let MonitoringListAirflowLogsOptions {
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
            "/api/v1/organizations/{organization_id}/monitoring/airflows/{instance_id}/logs",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("instance_id", &instance_id, "simple", false)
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

    /// Get the Bifrost data-consumption audit event feed (paginated, newest
    /// first). Restricted to organization editors/admins — the per-event feed
    /// names who touched sensitive data (mirrors `get_monitoring_logs`'s gate).
    ///
    /// `GET /api/v1/organizations/{organization_id}/monitoring/bifrost/events`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (401, 403, 404).
    pub fn list_bifrost_events(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<MonitoringListBifrostEventsOptions>>,
    ) -> crate::api::Call<crate::models::BifrostEventsResponse> {
        let MonitoringListBifrostEventsOptions {
            range,
            search,
            protocol,
            status,
            cursor,
            limit,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/monitoring/bifrost/events",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_optional_query_param("range", range)
        .with_optional_query_param("search", search)
        .with_optional_query_param("protocol", protocol)
        .with_optional_query_param("status", status)
        .with_optional_query_param("cursor", cursor)
        .with_optional_query_param("limit", limit)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Every item of [`Self::list_bifrost_events`], fetching further pages on demand.
    /// [`pages`](crate::api::Paginator::pages) walks the pages instead.
    pub fn list_bifrost_events_iter(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<MonitoringListBifrostEventsOptions>>,
    ) -> crate::api::Paginator<crate::models::BifrostEventsResponse, crate::models::BifrostEventDto>
    {
        static WALK: crate::api::pagination::Walk<MonitoringListBifrostEventsOptions> =
            crate::api::pagination::Walk::Cursor {
                get: |options| options.cursor.clone(),
                set: |options, cursor| options.cursor = Some(cursor),
            };
        let this = self.clone();
        let call = move |options: MonitoringListBifrostEventsOptions| {
            this.list_bifrost_events(organization_id.clone(), options)
        };
        crate::api::Paginator::new(
            options.into().unwrap_or_default(),
            WALK,
            crate::api::pages::MONITORING_LIST_BIFROST_EVENTS,
            call,
        )
    }

    /// Get Bifrost data-consumption KPI aggregates for an organization.
    ///
    /// `GET /api/v1/organizations/{organization_id}/monitoring/bifrost/overview`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (401, 403, 404).
    pub fn retrieve_bifrost_overview(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<MonitoringRetrieveBifrostOverviewOptions>>,
    ) -> crate::api::Call<crate::models::BifrostOverviewResponse> {
        let MonitoringRetrieveBifrostOverviewOptions { range } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/monitoring/bifrost/overview",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_optional_query_param("range", range)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Get Bifrost data-consumption volume over time, broken down by protocol.
    ///
    /// `GET /api/v1/organizations/{organization_id}/monitoring/bifrost/timeseries`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (401, 403, 404).
    pub fn list_bifrost_timeseries(
        &self,
        organization_id: uuid::Uuid,
        options: MonitoringListBifrostTimeseriesOptions,
    ) -> crate::api::Call<crate::models::BifrostTimeseriesResponse> {
        let MonitoringListBifrostTimeseriesOptions { range, metric } = options;

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/monitoring/bifrost/timeseries",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_optional_query_param("range", range)
        .with_query_param("metric", &metric)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Get Bifrost data-consumption top-N breakdown by table, principal,
    /// protocol, or sensitivity tier.
    ///
    /// `dimension=tier` is NOT a LogsQL grouping (Bifrost events carry no
    /// sensitivity tier — classification lives in Console/Vauban, not Bifrost):
    /// this handler runs the `table` grouping and joins each table's tier from
    /// `table_classifications_service` at read time (ADR-0022), bucketing any
    /// table with no classification row as `"unclassified"` — never fabricated.
    ///
    /// `GET /api/v1/organizations/{organization_id}/monitoring/bifrost/top`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (401, 403, 404).
    pub fn retrieve_bifrost_top(
        &self,
        organization_id: uuid::Uuid,
        options: MonitoringRetrieveBifrostTopOptions,
    ) -> crate::api::Call<crate::models::BifrostTopResponse> {
        let MonitoringRetrieveBifrostTopOptions { range, dimension } = options;

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/monitoring/bifrost/top",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_optional_query_param("range", range)
        .with_query_param("dimension", &dimension)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Get historical logs for a Compute Dock (all its pods in the org namespace).
    ///
    /// Ownership check is copied verbatim from the metrics twin; scoping filters by
    /// the harbor's workload namespace and the
    /// `hyperfluid.nudibranches.tech/compute-dock` pod label.
    ///
    /// `GET /api/v1/organizations/{organization_id}/monitoring/compute-docks/{compute_dock_id}/logs`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (401, 403, 404).
    pub fn list_compute_dock_logs(
        &self,
        organization_id: uuid::Uuid,
        compute_dock_id: uuid::Uuid,
        options: impl Into<Option<MonitoringListComputeDockLogsOptions>>,
    ) -> crate::api::Call<crate::models::ResourceLogsResponse> {
        let MonitoringListComputeDockLogsOptions {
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

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/monitoring/compute-docks/{compute_dock_id}/logs")

        .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_styled_path_param("compute_dock_id", &compute_dock_id, "simple", false)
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

    /// Get historical resource metrics for a Compute Dock.
    ///
    /// A dock spans many pods (login, REST API, slurmctld, worker `slurmd`), all
    /// stamped with the `hyperfluid.nudibranches.tech/compute-dock` pod label; the
    /// PromQL panels join series against that label in the org namespace.
    ///
    /// `GET /api/v1/organizations/{organization_id}/monitoring/compute-docks/{compute_dock_id}/metrics`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (401, 403, 404).
    pub fn list_compute_dock_metrics(
        &self,
        organization_id: uuid::Uuid,
        compute_dock_id: uuid::Uuid,
        options: impl Into<Option<MonitoringListComputeDockMetricsOptions>>,
    ) -> crate::api::Call<crate::models::ResourceMetricsResponse> {
        let MonitoringListComputeDockMetricsOptions { range } = options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/monitoring/compute-docks/{compute_dock_id}/metrics")

        .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_styled_path_param("compute_dock_id", &compute_dock_id, "simple", false)
            .with_optional_query_param("range", range)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// List the metric names a container app exposes.
    ///
    /// Names come from the app's own `spec.metrics` endpoint, as collected by the
    /// `tenant-apps` scrape job. Empty when the app declares no metrics endpoint or
    /// has not been scraped in the window.
    ///
    /// `GET /api/v1/organizations/{organization_id}/monitoring/container-apps/{app_id}/custom-metrics/names`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (401, 403, 404).
    pub fn list_container_app_custom_metrics_names(
        &self,
        organization_id: uuid::Uuid,
        app_id: uuid::Uuid,
        options: impl Into<Option<MonitoringListContainerAppCustomMetricsNamesOptions>>,
    ) -> crate::api::Call<crate::models::CustomMetricNamesResponse> {
        let MonitoringListContainerAppCustomMetricsNamesOptions { range } =
            options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/monitoring/container-apps/{app_id}/custom-metrics/names")

        .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_styled_path_param("app_id", &app_id, "simple", false)
            .with_optional_query_param("range", range)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Run a PromQL query over a container app's own custom metrics.
    ///
    /// This is the one place a caller-written PromQL expression reaches the metrics
    /// store (ADR-0051). It cannot read anything but this app's series: the store
    /// applies `{job="tenant-apps",namespace=…,container_app=…}` to every selector
    /// of the query. Malformed PromQL is a 400 carrying the store's message.
    ///
    /// `POST /api/v1/organizations/{organization_id}/monitoring/container-apps/{app_id}/custom-metrics/query`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 401, 403, 404).
    pub fn custom_metrics_query_container_app(
        &self,
        organization_id: uuid::Uuid,
        app_id: uuid::Uuid,
        custom_metrics_query_request: crate::models::CustomMetricsQueryRequest,
    ) -> crate::api::Call<crate::models::CustomMetricsQueryResponse> {
        crate::request::Request::new(http::Method::POST, "/api/v1/organizations/{organization_id}/monitoring/container-apps/{app_id}/custom-metrics/query")

        .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_styled_path_param("app_id", &app_id, "simple", false)
            .with_body_param(custom_metrics_query_request)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Get historical logs for a container app deployment.
    ///
    /// `GET /api/v1/organizations/{organization_id}/monitoring/container-apps/{app_id}/logs`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (401, 403, 404).
    pub fn list_container_app_logs(
        &self,
        organization_id: uuid::Uuid,
        app_id: uuid::Uuid,
        options: impl Into<Option<MonitoringListContainerAppLogsOptions>>,
    ) -> crate::api::Call<crate::models::ResourceLogsResponse> {
        let MonitoringListContainerAppLogsOptions {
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
            "/api/v1/organizations/{organization_id}/monitoring/container-apps/{app_id}/logs",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("app_id", &app_id, "simple", false)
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

    /// Get metrics for a container app deployment.
    ///
    /// `GET /api/v1/organizations/{organization_id}/monitoring/container-apps/{app_id}/metrics`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (401, 403, 404).
    pub fn list_container_app_metrics(
        &self,
        organization_id: uuid::Uuid,
        app_id: uuid::Uuid,
        options: impl Into<Option<MonitoringListContainerAppMetricsOptions>>,
    ) -> crate::api::Call<crate::models::ResourceMetricsResponse> {
        let MonitoringListContainerAppMetricsOptions { range } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/monitoring/container-apps/{app_id}/metrics",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("app_id", &app_id, "simple", false)
        .with_optional_query_param("range", range)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Current fill of each persistent volume of a container app, from the
    /// kubelet's volume stats — the "how full is my disk" figure the Environment
    /// tab shows beside every `spec.persistence` entry.
    ///
    /// Claims are addressed by their exact name (`<app>-<volume>`, the operator's
    /// naming, shared through `hf_lib_domain_caas::persistence`) rather than by a
    /// label join, so an app whose slug is a prefix of another's never picks up
    /// the neighbour's volume. A volume without a recent sample — the kubelet only
    /// reports a claim while a pod has it mounted, so a stopped app goes quiet —
    /// comes back with `null` figures; a metrics-store failure is a 5xx, never a
    /// row of nulls.
    ///
    /// `GET /api/v1/organizations/{organization_id}/monitoring/container-apps/{app_id}/volumes`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (401, 403, 404).
    pub fn list_container_app_volumes(
        &self,
        organization_id: uuid::Uuid,
        app_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::ContainerAppVolumesResponse> {
        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/monitoring/container-apps/{app_id}/volumes",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("app_id", &app_id, "simple", false)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Get historical logs for a Trino data dock (its whole dedicated namespace).
    ///
    /// `GET /api/v1/organizations/{organization_id}/monitoring/data-docks/{data_dock_id}/logs`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (401, 403, 404).
    pub fn list_data_dock_logs(
        &self,
        organization_id: uuid::Uuid,
        data_dock_id: uuid::Uuid,
        options: impl Into<Option<MonitoringListDataDockLogsOptions>>,
    ) -> crate::api::Call<crate::models::ResourceLogsResponse> {
        let MonitoringListDataDockLogsOptions {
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
            "/api/v1/organizations/{organization_id}/monitoring/data-docks/{data_dock_id}/logs",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("data_dock_id", &data_dock_id, "simple", false)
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

    /// Get metrics for a Trino data dock.
    ///
    /// `GET /api/v1/organizations/{organization_id}/monitoring/data-docks/{data_dock_id}/metrics`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (401, 403, 404).
    pub fn list_data_dock_metrics(
        &self,
        organization_id: uuid::Uuid,
        data_dock_id: uuid::Uuid,
        options: impl Into<Option<MonitoringListDataDockMetricsOptions>>,
    ) -> crate::api::Call<crate::models::ResourceMetricsResponse> {
        let MonitoringListDataDockMetricsOptions { range } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/monitoring/data-docks/{data_dock_id}/metrics",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_styled_path_param("data_dock_id", &data_dock_id, "simple", false)
        .with_optional_query_param("range", range)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Get historical logs for a dev workstation.
    ///
    /// `GET /api/v1/organizations/{organization_id}/monitoring/dev-workstations/{workstation_id}/logs`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (401, 403, 404).
    pub fn list_dev_workstation_logs(
        &self,
        organization_id: uuid::Uuid,
        workstation_id: uuid::Uuid,
        options: impl Into<Option<MonitoringListDevWorkstationLogsOptions>>,
    ) -> crate::api::Call<crate::models::ResourceLogsResponse> {
        let MonitoringListDevWorkstationLogsOptions {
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

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/monitoring/dev-workstations/{workstation_id}/logs")

        .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_styled_path_param("workstation_id", &workstation_id, "simple", false)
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

    /// Get historical resource metrics for a dev workstation.
    ///
    /// Distinct from the owner-only live `/api/dev/workstations/{id}/metrics`
    /// endpoint: this serves the same PromQL-backed panel set as every other
    /// monitoring resource, scoped to the workstation's single pod.
    ///
    /// `GET /api/v1/organizations/{organization_id}/monitoring/dev-workstations/{workstation_id}/metrics`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (401, 403, 404).
    pub fn list_dev_workstation_metrics(
        &self,
        organization_id: uuid::Uuid,
        workstation_id: uuid::Uuid,
        options: impl Into<Option<MonitoringListDevWorkstationMetricsOptions>>,
    ) -> crate::api::Call<crate::models::ResourceMetricsResponse> {
        let MonitoringListDevWorkstationMetricsOptions { range } =
            options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/monitoring/dev-workstations/{workstation_id}/metrics")

        .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_styled_path_param("workstation_id", &workstation_id, "simple", false)
            .with_optional_query_param("range", range)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Report on the latest template-setup-script run of a dev workstation.
    ///
    /// `GET /api/v1/organizations/{organization_id}/monitoring/dev-workstations/{workstation_id}/setup-report`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (401, 403, 404).
    pub fn retrieve_dev_workstation_setup_report(
        &self,
        organization_id: uuid::Uuid,
        workstation_id: uuid::Uuid,
    ) -> crate::api::Call<crate::models::DevWorkstationSetupReportResponse> {
        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/monitoring/dev-workstations/{workstation_id}/setup-report")

        .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_styled_path_param("workstation_id", &workstation_id, "simple", false)
            .with_options(&self.options)
        .json(&self.cfg)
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
    pub fn list_harbor_github_runner_egress_flows(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        name: &str,
        options: impl Into<Option<MonitoringListHarborGithubRunnerEgressFlowsOptions>>,
    ) -> crate::api::Call<crate::models::GithubRunnerPoolEgressFlowsResponse> {
        let MonitoringListHarborGithubRunnerEgressFlowsOptions {
            since_secs,
            verdict,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/monitoring/harbors/{harbor_id}/github-runners/{name}/egress-flows")

        .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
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
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 401, 403, 404, 500).
    pub fn list_harbor_github_runner_logs(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        name: &str,
        options: impl Into<Option<MonitoringListHarborGithubRunnerLogsOptions>>,
    ) -> crate::api::Call<crate::models::ResourceLogsResponse> {
        let MonitoringListHarborGithubRunnerLogsOptions {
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

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/monitoring/harbors/{harbor_id}/github-runners/{name}/logs")

        .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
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
    pub fn list_harbor_github_runner_metrics(
        &self,
        organization_id: uuid::Uuid,
        harbor_id: uuid::Uuid,
        name: &str,
        options: impl Into<Option<MonitoringListHarborGithubRunnerMetricsOptions>>,
    ) -> crate::api::Call<crate::models::ResourceMetricsResponse> {
        let MonitoringListHarborGithubRunnerMetricsOptions { range } =
            options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/monitoring/harbors/{harbor_id}/github-runners/{name}/metrics")

        .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_styled_path_param("harbor_id", &harbor_id, "simple", false)
            .with_path_param("name", name)
            .with_optional_query_param("range", range)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Get historical logs for a Valkey cache (HfKeyValueCache).
    ///
    /// `GET /api/v1/organizations/{organization_id}/monitoring/hf-key-value-caches/{cache_id}/logs`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (401, 403, 404).
    pub fn list_hf_key_value_cach_logs(
        &self,
        organization_id: uuid::Uuid,
        cache_id: uuid::Uuid,
        options: impl Into<Option<MonitoringListHfKeyValueCachLogsOptions>>,
    ) -> crate::api::Call<crate::models::ResourceLogsResponse> {
        let MonitoringListHfKeyValueCachLogsOptions {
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

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/monitoring/hf-key-value-caches/{cache_id}/logs")

        .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_styled_path_param("cache_id", &cache_id, "simple", false)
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

    /// Get metrics for a Valkey cache (HfKeyValueCache).
    ///
    /// `GET /api/v1/organizations/{organization_id}/monitoring/hf-key-value-caches/{cache_id}/metrics`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (401, 403, 404).
    pub fn list_hf_key_value_cach_metrics(
        &self,
        organization_id: uuid::Uuid,
        cache_id: uuid::Uuid,
        options: impl Into<Option<MonitoringListHfKeyValueCachMetricsOptions>>,
    ) -> crate::api::Call<crate::models::ResourceMetricsResponse> {
        let MonitoringListHfKeyValueCachMetricsOptions { range } =
            options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/monitoring/hf-key-value-caches/{cache_id}/metrics")

        .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_styled_path_param("cache_id", &cache_id, "simple", false)
            .with_optional_query_param("range", range)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Get historical logs for a Kafka service.
    ///
    /// `GET /api/v1/organizations/{organization_id}/monitoring/kafka-services/{kafka_service_id}/logs`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (401, 403, 404).
    pub fn list_kafka_service_logs(
        &self,
        organization_id: uuid::Uuid,
        kafka_service_id: uuid::Uuid,
        options: impl Into<Option<MonitoringListKafkaServiceLogsOptions>>,
    ) -> crate::api::Call<crate::models::ResourceLogsResponse> {
        let MonitoringListKafkaServiceLogsOptions {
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

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/monitoring/kafka-services/{kafka_service_id}/logs")

        .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_styled_path_param("kafka_service_id", &kafka_service_id, "simple", false)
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

    /// Get metrics for a Kafka service.
    ///
    /// `GET /api/v1/organizations/{organization_id}/monitoring/kafka-services/{kafka_service_id}/metrics`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (401, 403, 404).
    pub fn list_kafka_service_metrics(
        &self,
        organization_id: uuid::Uuid,
        kafka_service_id: uuid::Uuid,
        options: impl Into<Option<MonitoringListKafkaServiceMetricsOptions>>,
    ) -> crate::api::Call<crate::models::ResourceMetricsResponse> {
        let MonitoringListKafkaServiceMetricsOptions { range } = options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/monitoring/kafka-services/{kafka_service_id}/metrics")

        .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_styled_path_param("kafka_service_id", &kafka_service_id, "simple", false)
            .with_optional_query_param("range", range)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Get org-level logs across all of the organization's namespaces.
    ///
    /// Restricted to organization editors/admins: viewers keep the per-resource
    /// logs tabs, but the org-wide view spans every namespace (including the CNPG
    /// pods) and is refused outright for non-editors instead of redacted.
    ///
    /// `GET /api/v1/organizations/{organization_id}/monitoring/logs`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (401, 403, 404).
    pub fn list_logs(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<MonitoringListLogsOptions>>,
    ) -> crate::api::Call<crate::models::ResourceLogsResponse> {
        let MonitoringListLogsOptions {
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
            "/api/v1/organizations/{organization_id}/monitoring/logs",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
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

    /// Get historical logs for a managed PostgreSQL instance.
    ///
    /// Sensitive-line parity with the live SSE path: non-editor members get the
    /// same `is_sensitive_postgres_log` redaction the streaming endpoint applies.
    ///
    /// `GET /api/v1/organizations/{organization_id}/monitoring/managed-postgresqls/{instance_id}/logs`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (401, 403, 404).
    pub fn list_managed_postgresql_logs(
        &self,
        organization_id: uuid::Uuid,
        instance_id: uuid::Uuid,
        options: impl Into<Option<MonitoringListManagedPostgresqlLogsOptions>>,
    ) -> crate::api::Call<crate::models::ResourceLogsResponse> {
        let MonitoringListManagedPostgresqlLogsOptions {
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

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/monitoring/managed-postgresqls/{instance_id}/logs")

        .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_styled_path_param("instance_id", &instance_id, "simple", false)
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

    /// Get metrics for a managed PostgreSQL instance.
    ///
    /// `GET /api/v1/organizations/{organization_id}/monitoring/managed-postgresqls/{instance_id}/metrics`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (401, 403, 404).
    pub fn list_managed_postgresql_metrics(
        &self,
        organization_id: uuid::Uuid,
        instance_id: uuid::Uuid,
        options: impl Into<Option<MonitoringListManagedPostgresqlMetricsOptions>>,
    ) -> crate::api::Call<crate::models::ResourceMetricsResponse> {
        let MonitoringListManagedPostgresqlMetricsOptions { range } =
            options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/monitoring/managed-postgresqls/{instance_id}/metrics")

        .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_styled_path_param("instance_id", &instance_id, "simple", false)
            .with_optional_query_param("range", range)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Get historical logs for a model serving deployment.
    ///
    /// `GET /api/v1/organizations/{organization_id}/monitoring/model-servings/{name}/logs`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (401, 403, 404).
    pub fn list_model_serving_logs(
        &self,
        organization_id: uuid::Uuid,
        name: &str,
        options: impl Into<Option<MonitoringListModelServingLogsOptions>>,
    ) -> crate::api::Call<crate::models::ResourceLogsResponse> {
        let MonitoringListModelServingLogsOptions {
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
            "/api/v1/organizations/{organization_id}/monitoring/model-servings/{name}/logs",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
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
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Get metrics for a model serving deployment.
    ///
    /// `GET /api/v1/organizations/{organization_id}/monitoring/model-servings/{name}/metrics`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (401, 403, 404).
    pub fn list_model_serving_metrics(
        &self,
        organization_id: uuid::Uuid,
        name: &str,
        options: impl Into<Option<MonitoringListModelServingMetricsOptions>>,
    ) -> crate::api::Call<crate::models::ResourceMetricsResponse> {
        let MonitoringListModelServingMetricsOptions { range } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/monitoring/model-servings/{name}/metrics",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_path_param("name", name)
        .with_optional_query_param("range", range)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Get the logs of one Nextflow run: its head, its task pods (including the
    /// ones Nextflow already deleted) and its cleanup Job.
    ///
    /// A run whose head has not been scheduled yet (no task namespace on its CR)
    /// answers **200 with an empty entry list**, so the Logs tab shows its empty
    /// state instead of an error while the run is queued.
    ///
    /// `GET /api/v1/organizations/{organization_id}/monitoring/nextflows/{nextflow_id}/runs/{run_id}/logs`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 401, 403, 404, 500).
    pub fn list_nextflow_run_logs(
        &self,
        organization_id: uuid::Uuid,
        nextflow_id: uuid::Uuid,
        run_id: uuid::Uuid,
        options: impl Into<Option<MonitoringListNextflowRunLogsOptions>>,
    ) -> crate::api::Call<crate::models::ResourceLogsResponse> {
        let MonitoringListNextflowRunLogsOptions {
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
            role,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/monitoring/nextflows/{nextflow_id}/runs/{run_id}/logs")

        .with_styled_path_param("organization_id", &organization_id, "simple", false)
            .with_styled_path_param("nextflow_id", &nextflow_id, "simple", false)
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
            .with_optional_query_param("role", role)
            .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Get org-level monitoring overview.
    ///
    /// `GET /api/v1/organizations/{organization_id}/monitoring/overview`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (401, 403).
    pub fn retrieve_overview(
        &self,
        organization_id: uuid::Uuid,
        options: impl Into<Option<MonitoringRetrieveOverviewOptions>>,
    ) -> crate::api::Call<crate::models::ResourceMetricsResponse> {
        let MonitoringRetrieveOverviewOptions { range } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/monitoring/overview",
        )
        .with_styled_path_param("organization_id", &organization_id, "simple", false)
        .with_optional_query_param("range", range)
        .with_options(&self.options)
        .json(&self.cfg)
    }
}
