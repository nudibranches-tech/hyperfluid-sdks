// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Query and header parameters of [`Monitoring::list_flink_deployment_logs`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct MonitoringListFlinkDeploymentLogsOptions {
    /// The `range` query parameter.
    pub range: Option<MetricsRange>,
    /// Optional free-text search term, matched against the log message. Interpreted according to `search_mode`.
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
    /// Optional CRI stream filter (`stdout` | `stderr`).
    pub stream: Option<LogStream>,
    /// Optional severity filter.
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
    /// `parts` field says what each part holds.
    pub include: Option<LogsInclude>,
    /// Only the pods of this component: `jobmanager` or `taskmanager`. Omitted: every pod
    /// of the deployment.
    pub component: Option<FlinkComponent>,
    /// The number of newest lines to return (clamped to 1..=1000). Takes the place of the
    /// shared `limit` when both are given and is the smaller of the two.
    pub tail: Option<i32>,
}

impl MonitoringListFlinkDeploymentLogsOptions {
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
            component: None,
            tail: None,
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

    /// Sets the `component` query parameter.
    #[must_use]
    pub fn component(mut self, component: impl Into<FlinkComponent>) -> Self {
        self.component = Some(component.into());
        self
    }

    /// Sets the `component` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_component(mut self, component: Option<FlinkComponent>) -> Self {
        self.component = component;
        self
    }

    /// Sets the `tail` query parameter.
    #[must_use]
    pub fn tail(mut self, tail: impl Into<i32>) -> Self {
        self.tail = Some(tail.into());
        self
    }

    /// Sets the `tail` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_tail(mut self, tail: Option<i32>) -> Self {
        self.tail = tail;
        self
    }
}

/// Query and header parameters of [`Monitoring::list_flink_deployment_metrics`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct MonitoringListFlinkDeploymentMetricsOptions {
    /// Trailing window ending now (default `1h`). Not combined with `from`/`to`.
    pub range: Option<MetricsRange>,
    /// Start of an explicit window, RFC 3339. Given with `to`.
    pub from: Option<chrono::DateTime<chrono::Utc>>,
    /// End of an explicit window, RFC 3339, after `from`. The window is fitted
    /// (read up to now, its newest 30 days, at least one step) and echoed.
    pub to: Option<chrono::DateTime<chrono::Utc>>,
}

impl MonitoringListFlinkDeploymentMetricsOptions {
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

/// Query and header parameters of [`Monitoring::list_kafka_replication_metrics`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct MonitoringListKafkaReplicationMetricsOptions {
    /// Trailing window ending now (default `1h`). Not combined with `from`/`to`.
    pub range: Option<MetricsRange>,
    /// Start of an explicit window, RFC 3339. Given with `to`.
    pub from: Option<chrono::DateTime<chrono::Utc>>,
    /// End of an explicit window, RFC 3339, after `from`. The window is fitted
    /// (read up to now, its newest 30 days, at least one step) and echoed.
    pub to: Option<chrono::DateTime<chrono::Utc>>,
}

impl MonitoringListKafkaReplicationMetricsOptions {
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

/// Query and header parameters of [`Monitoring::list_ai_agent_metrics`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct MonitoringListAiAgentMetricsOptions {
    /// Trailing window ending now (default `1h`). Not combined with `from`/`to`.
    pub range: Option<MetricsRange>,
    /// Start of an explicit window, RFC 3339. Given with `to`.
    pub from: Option<chrono::DateTime<chrono::Utc>>,
    /// End of an explicit window, RFC 3339, after `from`. The window is fitted
    /// (read up to now, its newest 30 days, at least one step) and echoed.
    pub to: Option<chrono::DateTime<chrono::Utc>>,
}

impl MonitoringListAiAgentMetricsOptions {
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

/// Query and header parameters of [`Monitoring::list_airflow_logs`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct MonitoringListAirflowLogsOptions {
    /// The `range` query parameter.
    pub range: Option<MetricsRange>,
    /// Optional free-text search term, matched against the log message. Interpreted according to `search_mode`.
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
    /// Optional CRI stream filter (`stdout` | `stderr`).
    pub stream: Option<LogStream>,
    /// Optional severity filter.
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
    /// `parts` field says what each part holds.
    pub include: Option<LogsInclude>,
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

/// Query and header parameters of [`Monitoring::list_logs`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct MonitoringListLogsOptions {
    /// The `range` query parameter.
    pub range: Option<MetricsRange>,
    /// Optional free-text search term, matched against the log message. Interpreted according to `search_mode`.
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
    /// Optional CRI stream filter (`stdout` | `stderr`).
    pub stream: Option<LogStream>,
    /// Optional severity filter.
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
    /// `parts` field says what each part holds.
    pub include: Option<LogsInclude>,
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

/// Query and header parameters of [`Monitoring::list_nextflow_run_logs`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct MonitoringListNextflowRunLogsOptions {
    /// The `range` query parameter.
    pub range: Option<MetricsRange>,
    /// Optional free-text search term, matched against the log message. Interpreted according to `search_mode`.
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
    /// Optional CRI stream filter (`stdout` | `stderr`).
    pub stream: Option<LogStream>,
    /// Optional severity filter.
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
    /// `parts` field says what each part holds.
    pub include: Option<LogsInclude>,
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
            include: None,
            role: None,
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

    /// Sets the `role` query parameter.
    #[must_use]
    pub fn role(mut self, role: impl Into<NextflowPodRole>) -> Self {
        self.role = Some(role.into());
        self
    }

    /// Sets the `role` query parameter, or unsets it with `None`.
    #[must_use]
    pub fn maybe_role(mut self, role: Option<NextflowPodRole>) -> Self {
        self.role = role;
        self
    }
}

/// Query and header parameters of [`Monitoring::retrieve_overview`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct MonitoringRetrieveOverviewOptions {
    /// Trailing window ending now (default `1h`). Not combined with `from`/`to`.
    pub range: Option<MetricsRange>,
    /// Start of an explicit window, RFC 3339. Given with `to`.
    pub from: Option<chrono::DateTime<chrono::Utc>>,
    /// End of an explicit window, RFC 3339, after `from`. The window is fitted
    /// (read up to now, its newest 30 days, at least one step) and echoed.
    pub to: Option<chrono::DateTime<chrono::Utc>>,
}

impl MonitoringRetrieveOverviewOptions {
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

/// Query and header parameters of [`Monitoring::list_scheduled_query_metrics`].
#[derive(Clone, Debug, Default)]
#[non_exhaustive]
pub struct MonitoringListScheduledQueryMetricsOptions {
    /// Trailing window ending now (default `1h`). Not combined with `from`/`to`.
    pub range: Option<MetricsRange>,
    /// Start of an explicit window, RFC 3339. Given with `to`.
    pub from: Option<chrono::DateTime<chrono::Utc>>,
    /// End of an explicit window, RFC 3339, after `from`. The window is fitted
    /// (read up to now, its newest 30 days, at least one step) and echoed.
    pub to: Option<chrono::DateTime<chrono::Utc>>,
}

impl MonitoringListScheduledQueryMetricsOptions {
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

    /// The bifrost API, with the options of this one.
    #[must_use]
    pub fn bifrost(&self) -> super::MonitoringBifrost {
        super::MonitoringBifrost::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The compute docks API, with the options of this one.
    #[must_use]
    pub fn compute_docks(&self) -> super::MonitoringComputeDocks {
        super::MonitoringComputeDocks::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The container apps API, with the options of this one.
    #[must_use]
    pub fn container_apps(&self) -> super::MonitoringContainerApps {
        super::MonitoringContainerApps::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The data docks API, with the options of this one.
    #[must_use]
    pub fn data_docks(&self) -> super::MonitoringDataDocks {
        super::MonitoringDataDocks::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The dev workstations API, with the options of this one.
    #[must_use]
    pub fn dev_workstations(&self) -> super::MonitoringDevWorkstations {
        super::MonitoringDevWorkstations::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The harbors API, with the options of this one.
    #[must_use]
    pub fn harbors(&self) -> super::MonitoringHarbors {
        super::MonitoringHarbors::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The hf key value caches API, with the options of this one.
    #[must_use]
    pub fn hf_key_value_caches(&self) -> super::MonitoringHfKeyValueCaches {
        super::MonitoringHfKeyValueCaches::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The hf rabbitmqs API, with the options of this one.
    #[must_use]
    pub fn hf_rabbitmqs(&self) -> super::MonitoringHfRabbitmqs {
        super::MonitoringHfRabbitmqs::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The kafka services API, with the options of this one.
    #[must_use]
    pub fn kafka_services(&self) -> super::MonitoringKafkaServices {
        super::MonitoringKafkaServices::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// The managed postgresqls API, with the options of this one.
    #[must_use]
    pub fn managed_postgresqls(&self) -> super::MonitoringManagedPostgresqls {
        super::MonitoringManagedPostgresqls::new(self.cfg.clone())
            .with_options(self.options.clone())
    }

    /// The model servings API, with the options of this one.
    #[must_use]
    pub fn model_servings(&self) -> super::MonitoringModelServings {
        super::MonitoringModelServings::new(self.cfg.clone()).with_options(self.options.clone())
    }

    /// Get the historical logs of one Flink deployment, newest first.
    ///
    /// `GET /api/v1/flink-deployments/{deployment_id}/logs`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 401, 403, 404, 503, 504).
    pub fn list_flink_deployment_logs(
        &self,
        deployment_id: uuid::Uuid,
        options: impl Into<Option<MonitoringListFlinkDeploymentLogsOptions>>,
    ) -> crate::api::Call<crate::models::ResourceLogsResponse> {
        let MonitoringListFlinkDeploymentLogsOptions {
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
            component,
            tail,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/flink-deployments/{deployment_id}/logs",
        )
        .with_styled_path_param("deployment_id", deployment_id, "simple", false)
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
        .with_optional_query_param("component", component)
        .with_optional_query_param("tail", tail)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Get the metrics of one Flink deployment.
    ///
    /// `GET /api/v1/flink-deployments/{deployment_id}/metrics`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (401, 403, 404).
    pub fn list_flink_deployment_metrics(
        &self,
        deployment_id: uuid::Uuid,
        options: impl Into<Option<MonitoringListFlinkDeploymentMetricsOptions>>,
    ) -> crate::api::Call<crate::models::ResourceMetricsResponse> {
        let MonitoringListFlinkDeploymentMetricsOptions { range, from, to } =
            options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/flink-deployments/{deployment_id}/metrics",
        )
        .with_styled_path_param("deployment_id", deployment_id, "simple", false)
        .with_optional_query_param("range", range)
        .with_optional_query_param("from", from)
        .with_optional_query_param("to", to)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Get the metrics of one Kafka replication.
    ///
    /// `GET /api/v1/kafka-replications/{replication_id}/metrics`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (401, 403, 404).
    pub fn list_kafka_replication_metrics(
        &self,
        replication_id: uuid::Uuid,
        options: impl Into<Option<MonitoringListKafkaReplicationMetricsOptions>>,
    ) -> crate::api::Call<crate::models::ResourceMetricsResponse> {
        let MonitoringListKafkaReplicationMetricsOptions { range, from, to } =
            options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/kafka-replications/{replication_id}/metrics",
        )
        .with_styled_path_param("replication_id", replication_id, "simple", false)
        .with_optional_query_param("range", range)
        .with_optional_query_param("from", from)
        .with_optional_query_param("to", to)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Get metrics for an AI agent — the routing pod and every capability it dispatches to.
    ///
    /// Covers the agent and each of its capabilities; every series is named after one of
    /// them.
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
        let MonitoringListAiAgentMetricsOptions { range, from, to } =
            options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/monitoring/ai-agents/{agent_id}/metrics",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("agent_id", agent_id, "simple", false)
        .with_optional_query_param("range", range)
        .with_optional_query_param("from", from)
        .with_optional_query_param("to", to)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Get historical logs for an Airflow environment's component pods
    /// (api-server/scheduler/dag-processor/triggerer/db-migrate).
    ///
    /// `GET /api/v1/organizations/{organization_id}/monitoring/airflows/{instance_id}/logs`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (401, 403, 404, 503, 504).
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
            include,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/monitoring/airflows/{instance_id}/logs",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_styled_path_param("instance_id", instance_id, "simple", false)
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

    /// Get org-level logs across all of the organization's namespaces.
    ///
    /// For organization editors and admins only. Viewers read the logs of each resource
    /// instead.
    ///
    /// `GET /api/v1/organizations/{organization_id}/monitoring/logs`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (401, 403, 404, 503, 504).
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
            include,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/monitoring/logs",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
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

    /// Get the logs of one Nextflow run: its head, its task pods (including the
    /// ones Nextflow already deleted) and its cleanup Job.
    ///
    /// A run that has not started yet answers **200 with an empty entry list**.
    ///
    /// `GET /api/v1/organizations/{organization_id}/monitoring/nextflows/{nextflow_id}/runs/{run_id}/logs`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 401, 403, 404, 500, 503, 504).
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
            include,
            role,
        } = options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/monitoring/nextflows/{nextflow_id}/runs/{run_id}/logs")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("nextflow_id", nextflow_id, "simple", false)
            .with_styled_path_param("run_id", run_id, "simple", false)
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
        let MonitoringRetrieveOverviewOptions { range, from, to } =
            options.into().unwrap_or_default();

        crate::request::Request::new(
            http::Method::GET,
            "/api/v1/organizations/{organization_id}/monitoring/overview",
        )
        .with_styled_path_param("organization_id", organization_id, "simple", false)
        .with_optional_query_param("range", range)
        .with_optional_query_param("from", from)
        .with_optional_query_param("to", to)
        .with_options(&self.options)
        .json(&self.cfg)
    }

    /// Get metrics for a scheduled query.
    ///
    /// One panel: the query's consecutive failed scheduled runs. A query without a live
    /// schedule answers 200 with an empty series.
    ///
    /// `GET /api/v1/organizations/{organization_id}/monitoring/scheduled-queries/{query_id}/metrics`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (401, 403, 404, 500).
    pub fn list_scheduled_query_metrics(
        &self,
        organization_id: uuid::Uuid,
        query_id: uuid::Uuid,
        options: impl Into<Option<MonitoringListScheduledQueryMetricsOptions>>,
    ) -> crate::api::Call<crate::models::ResourceMetricsResponse> {
        let MonitoringListScheduledQueryMetricsOptions { range, from, to } =
            options.into().unwrap_or_default();

        crate::request::Request::new(http::Method::GET, "/api/v1/organizations/{organization_id}/monitoring/scheduled-queries/{query_id}/metrics")

        .with_styled_path_param("organization_id", organization_id, "simple", false)
            .with_styled_path_param("query_id", query_id, "simple", false)
            .with_optional_query_param("range", range)
            .with_optional_query_param("from", from)
            .with_optional_query_param("to", to)
            .with_options(&self.options)
        .json(&self.cfg)
    }
}
