// this file is @generated

import type { BifrostEventDto } from "../models/bifrostEventDto.js";
import type { BifrostEventStatus } from "../models/bifrostEventStatus.js";
import {
  type BifrostEventsResponse,
  BifrostEventsResponseSerializer,
} from "../models/bifrostEventsResponse.js";
import {
  type BifrostOverviewResponse,
  BifrostOverviewResponseSerializer,
} from "../models/bifrostOverviewResponse.js";
import type { BifrostProtocol } from "../models/bifrostProtocol.js";
import {
  type BifrostTimeseriesResponse,
  BifrostTimeseriesResponseSerializer,
} from "../models/bifrostTimeseriesResponse.js";
import {
  type BifrostTopResponse,
  BifrostTopResponseSerializer,
} from "../models/bifrostTopResponse.js";
import {
  type ContainerAppVolumesResponse,
  ContainerAppVolumesResponseSerializer,
} from "../models/containerAppVolumesResponse.js";
import {
  type CustomMetricNamesResponse,
  CustomMetricNamesResponseSerializer,
} from "../models/customMetricNamesResponse.js";
import {
  type CustomMetricsQueryRequest,
  CustomMetricsQueryRequestSerializer,
} from "../models/customMetricsQueryRequest.js";
import {
  type CustomMetricsQueryResponse,
  CustomMetricsQueryResponseSerializer,
} from "../models/customMetricsQueryResponse.js";
import {
  type DevWorkstationSetupReportResponse,
  DevWorkstationSetupReportResponseSerializer,
} from "../models/devWorkstationSetupReportResponse.js";
import {
  type GithubRunnerPoolEgressFlowsResponse,
  GithubRunnerPoolEgressFlowsResponseSerializer,
} from "../models/githubRunnerPoolEgressFlowsResponse.js";
import type { LogLevel } from "../models/logLevel.js";
import type { LogStream } from "../models/logStream.js";
import type { MetricsRange } from "../models/metricsRange.js";
import type { NextflowPodRole } from "../models/nextflowPodRole.js";
import {
  type ResourceLogsResponse,
  ResourceLogsResponseSerializer,
} from "../models/resourceLogsResponse.js";
import {
  type ResourceMetricsResponse,
  ResourceMetricsResponseSerializer,
} from "../models/resourceMetricsResponse.js";
import type { SearchMode } from "../models/searchMode.js";
import type { TimeseriesMetric } from "../models/timeseriesMetric.js";
import type { TopDimension } from "../models/topDimension.js";
import type { APIPromise } from "../apiPromise.js";
import { PagePromise } from "../pagination.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `listAiAgentMetrics`. */
export interface MonitoringListAiAgentMetricsOptions {
  range?: MetricsRange | undefined;
}

/** The query and header parameters of `listAirflowLogs`. */
export interface MonitoringListAirflowLogsOptions {
  range?: MetricsRange | undefined;
  /**
   * Optional free-text search term, matched against the log message.
   * Embedded as an escaped, case-insensitive LogsQL regex filter — never
   * raw query syntax. Interpreted according to `search_mode`.
   */
  search?: string | undefined;
  /**
   * How to interpret `search`: `text` (default, case-insensitive substring)
   * or `regex` (a validated RE2 pattern). Ignored when `search` is empty.
   */
  searchMode?: SearchMode | undefined;
  /**
   * Optional exact `kubernetes.pod_name` source filter (one entry from the
   * `sources` facet). Validated as a plausible k8s name and embedded as an
   * exact `:=` filter.
   */
  pod?: string | undefined;
  /**
   * Optional exact `kubernetes.container_name` source filter (one entry from
   * the `sources` facet). Validated as a plausible k8s name and embedded as
   * an exact `:=` filter.
   */
  container?: string | undefined;
  /**
   * Optional CRI stream filter (`stdout` | `stderr`). Maps to a static exact
   * `stream:="…"` LogsQL filter.
   */
  stream?: LogStream | undefined;
  /**
   * Optional severity filter. Maps to a static case-insensitive
   * prefix-token LogsQL clause over the unstructured message text
   * (heuristic — see ADR-0020; false positives accepted).
   */
  level?: LogLevel | undefined;
  /**
   * Optional custom window start (unix epoch SECONDS). When BOTH `start`
   * and `end` are provided they define the query window and `range` is
   * ignored; otherwise `range` applies. The effective (possibly
   * org-retention-clamped) window is echoed back in the response
   * `start`/`end` fields.
   */
  start?: number | undefined;
  /**
   * Optional custom window end (unix epoch SECONDS). See `start`. May be
   * slightly in the future (client clock slack); it is clamped to "now".
   */
  end?: number | undefined;
  /** Maximum number of entries to return (clamped to 1..=1000, default 500). */
  limit?: number | undefined;
}

/** The query and header parameters of `listBifrostEvents`. */
export interface MonitoringListBifrostEventsOptions {
  range?: MetricsRange | undefined;
  /**
   * Free-text search, matched case-insensitively as a substring against
   * the raw event line (fingerprint/table/principal — whichever field the
   * term appears in).
   */
  search?: string | undefined;
  protocol?: BifrostProtocol | undefined;
  status?: BifrostEventStatus | undefined;
  /**
   * Opaque pagination cursor from a previous page's `next_cursor`. Absent
   * for the first page.
   */
  cursor?: string | undefined;
  /** Page size, clamped to 1..=500 (default 100). */
  limit?: number | undefined;
}

/** The query and header parameters of `retrieveBifrostOverview`. */
export interface MonitoringRetrieveBifrostOverviewOptions {
  range?: MetricsRange | undefined;
}

/** The query and header parameters of `listBifrostTimeseries`. */
export interface MonitoringListBifrostTimeseriesOptions {
  range?: MetricsRange | undefined;
  metric: TimeseriesMetric;
}

/** The query and header parameters of `retrieveBifrostTop`. */
export interface MonitoringRetrieveBifrostTopOptions {
  range?: MetricsRange | undefined;
  dimension: TopDimension;
}

/** The query and header parameters of `listComputeDockLogs`. */
export interface MonitoringListComputeDockLogsOptions {
  range?: MetricsRange | undefined;
  /**
   * Optional free-text search term, matched against the log message.
   * Embedded as an escaped, case-insensitive LogsQL regex filter — never
   * raw query syntax. Interpreted according to `search_mode`.
   */
  search?: string | undefined;
  /**
   * How to interpret `search`: `text` (default, case-insensitive substring)
   * or `regex` (a validated RE2 pattern). Ignored when `search` is empty.
   */
  searchMode?: SearchMode | undefined;
  /**
   * Optional exact `kubernetes.pod_name` source filter (one entry from the
   * `sources` facet). Validated as a plausible k8s name and embedded as an
   * exact `:=` filter.
   */
  pod?: string | undefined;
  /**
   * Optional exact `kubernetes.container_name` source filter (one entry from
   * the `sources` facet). Validated as a plausible k8s name and embedded as
   * an exact `:=` filter.
   */
  container?: string | undefined;
  /**
   * Optional CRI stream filter (`stdout` | `stderr`). Maps to a static exact
   * `stream:="…"` LogsQL filter.
   */
  stream?: LogStream | undefined;
  /**
   * Optional severity filter. Maps to a static case-insensitive
   * prefix-token LogsQL clause over the unstructured message text
   * (heuristic — see ADR-0020; false positives accepted).
   */
  level?: LogLevel | undefined;
  /**
   * Optional custom window start (unix epoch SECONDS). When BOTH `start`
   * and `end` are provided they define the query window and `range` is
   * ignored; otherwise `range` applies. The effective (possibly
   * org-retention-clamped) window is echoed back in the response
   * `start`/`end` fields.
   */
  start?: number | undefined;
  /**
   * Optional custom window end (unix epoch SECONDS). See `start`. May be
   * slightly in the future (client clock slack); it is clamped to "now".
   */
  end?: number | undefined;
  /** Maximum number of entries to return (clamped to 1..=1000, default 500). */
  limit?: number | undefined;
}

/** The query and header parameters of `listComputeDockMetrics`. */
export interface MonitoringListComputeDockMetricsOptions {
  range?: MetricsRange | undefined;
}

/** The query and header parameters of `listContainerAppCustomMetricsNames`. */
export interface MonitoringListContainerAppCustomMetricsNamesOptions {
  range?: MetricsRange | undefined;
}

/** The query and header parameters of `listContainerAppLogs`. */
export interface MonitoringListContainerAppLogsOptions {
  range?: MetricsRange | undefined;
  /**
   * Optional free-text search term, matched against the log message.
   * Embedded as an escaped, case-insensitive LogsQL regex filter — never
   * raw query syntax. Interpreted according to `search_mode`.
   */
  search?: string | undefined;
  /**
   * How to interpret `search`: `text` (default, case-insensitive substring)
   * or `regex` (a validated RE2 pattern). Ignored when `search` is empty.
   */
  searchMode?: SearchMode | undefined;
  /**
   * Optional exact `kubernetes.pod_name` source filter (one entry from the
   * `sources` facet). Validated as a plausible k8s name and embedded as an
   * exact `:=` filter.
   */
  pod?: string | undefined;
  /**
   * Optional exact `kubernetes.container_name` source filter (one entry from
   * the `sources` facet). Validated as a plausible k8s name and embedded as
   * an exact `:=` filter.
   */
  container?: string | undefined;
  /**
   * Optional CRI stream filter (`stdout` | `stderr`). Maps to a static exact
   * `stream:="…"` LogsQL filter.
   */
  stream?: LogStream | undefined;
  /**
   * Optional severity filter. Maps to a static case-insensitive
   * prefix-token LogsQL clause over the unstructured message text
   * (heuristic — see ADR-0020; false positives accepted).
   */
  level?: LogLevel | undefined;
  /**
   * Optional custom window start (unix epoch SECONDS). When BOTH `start`
   * and `end` are provided they define the query window and `range` is
   * ignored; otherwise `range` applies. The effective (possibly
   * org-retention-clamped) window is echoed back in the response
   * `start`/`end` fields.
   */
  start?: number | undefined;
  /**
   * Optional custom window end (unix epoch SECONDS). See `start`. May be
   * slightly in the future (client clock slack); it is clamped to "now".
   */
  end?: number | undefined;
  /** Maximum number of entries to return (clamped to 1..=1000, default 500). */
  limit?: number | undefined;
}

/** The query and header parameters of `listContainerAppMetrics`. */
export interface MonitoringListContainerAppMetricsOptions {
  range?: MetricsRange | undefined;
}

/** The query and header parameters of `listDataDockLogs`. */
export interface MonitoringListDataDockLogsOptions {
  range?: MetricsRange | undefined;
  /**
   * Optional free-text search term, matched against the log message.
   * Embedded as an escaped, case-insensitive LogsQL regex filter — never
   * raw query syntax. Interpreted according to `search_mode`.
   */
  search?: string | undefined;
  /**
   * How to interpret `search`: `text` (default, case-insensitive substring)
   * or `regex` (a validated RE2 pattern). Ignored when `search` is empty.
   */
  searchMode?: SearchMode | undefined;
  /**
   * Optional exact `kubernetes.pod_name` source filter (one entry from the
   * `sources` facet). Validated as a plausible k8s name and embedded as an
   * exact `:=` filter.
   */
  pod?: string | undefined;
  /**
   * Optional exact `kubernetes.container_name` source filter (one entry from
   * the `sources` facet). Validated as a plausible k8s name and embedded as
   * an exact `:=` filter.
   */
  container?: string | undefined;
  /**
   * Optional CRI stream filter (`stdout` | `stderr`). Maps to a static exact
   * `stream:="…"` LogsQL filter.
   */
  stream?: LogStream | undefined;
  /**
   * Optional severity filter. Maps to a static case-insensitive
   * prefix-token LogsQL clause over the unstructured message text
   * (heuristic — see ADR-0020; false positives accepted).
   */
  level?: LogLevel | undefined;
  /**
   * Optional custom window start (unix epoch SECONDS). When BOTH `start`
   * and `end` are provided they define the query window and `range` is
   * ignored; otherwise `range` applies. The effective (possibly
   * org-retention-clamped) window is echoed back in the response
   * `start`/`end` fields.
   */
  start?: number | undefined;
  /**
   * Optional custom window end (unix epoch SECONDS). See `start`. May be
   * slightly in the future (client clock slack); it is clamped to "now".
   */
  end?: number | undefined;
  /** Maximum number of entries to return (clamped to 1..=1000, default 500). */
  limit?: number | undefined;
}

/** The query and header parameters of `listDataDockMetrics`. */
export interface MonitoringListDataDockMetricsOptions {
  range?: MetricsRange | undefined;
}

/** The query and header parameters of `listDevWorkstationLogs`. */
export interface MonitoringListDevWorkstationLogsOptions {
  range?: MetricsRange | undefined;
  /**
   * Optional free-text search term, matched against the log message.
   * Embedded as an escaped, case-insensitive LogsQL regex filter — never
   * raw query syntax. Interpreted according to `search_mode`.
   */
  search?: string | undefined;
  /**
   * How to interpret `search`: `text` (default, case-insensitive substring)
   * or `regex` (a validated RE2 pattern). Ignored when `search` is empty.
   */
  searchMode?: SearchMode | undefined;
  /**
   * Optional exact `kubernetes.pod_name` source filter (one entry from the
   * `sources` facet). Validated as a plausible k8s name and embedded as an
   * exact `:=` filter.
   */
  pod?: string | undefined;
  /**
   * Optional exact `kubernetes.container_name` source filter (one entry from
   * the `sources` facet). Validated as a plausible k8s name and embedded as
   * an exact `:=` filter.
   */
  container?: string | undefined;
  /**
   * Optional CRI stream filter (`stdout` | `stderr`). Maps to a static exact
   * `stream:="…"` LogsQL filter.
   */
  stream?: LogStream | undefined;
  /**
   * Optional severity filter. Maps to a static case-insensitive
   * prefix-token LogsQL clause over the unstructured message text
   * (heuristic — see ADR-0020; false positives accepted).
   */
  level?: LogLevel | undefined;
  /**
   * Optional custom window start (unix epoch SECONDS). When BOTH `start`
   * and `end` are provided they define the query window and `range` is
   * ignored; otherwise `range` applies. The effective (possibly
   * org-retention-clamped) window is echoed back in the response
   * `start`/`end` fields.
   */
  start?: number | undefined;
  /**
   * Optional custom window end (unix epoch SECONDS). See `start`. May be
   * slightly in the future (client clock slack); it is clamped to "now".
   */
  end?: number | undefined;
  /** Maximum number of entries to return (clamped to 1..=1000, default 500). */
  limit?: number | undefined;
}

/** The query and header parameters of `listDevWorkstationMetrics`. */
export interface MonitoringListDevWorkstationMetricsOptions {
  range?: MetricsRange | undefined;
}

/** The query and header parameters of `listHarborGithubRunnerEgressFlows`. */
export interface MonitoringListHarborGithubRunnerEgressFlowsOptions {
  /**
   * Lookback window in seconds. Default 900 (15 min), clamped to
   * [`MAX_SINCE_SECS`].
   */
  sinceSecs?: number | undefined;
  /** `all` (default) | `forwarded` | `dropped`. Any other value is a 400. */
  verdict?: string | undefined;
}

/** The query and header parameters of `listHarborGithubRunnerLogs`. */
export interface MonitoringListHarborGithubRunnerLogsOptions {
  range?: MetricsRange | undefined;
  /**
   * Optional free-text search term, matched against the log message.
   * Embedded as an escaped, case-insensitive LogsQL regex filter — never
   * raw query syntax. Interpreted according to `search_mode`.
   */
  search?: string | undefined;
  /**
   * How to interpret `search`: `text` (default, case-insensitive substring)
   * or `regex` (a validated RE2 pattern). Ignored when `search` is empty.
   */
  searchMode?: SearchMode | undefined;
  /**
   * Optional exact `kubernetes.pod_name` source filter (one entry from the
   * `sources` facet). Validated as a plausible k8s name and embedded as an
   * exact `:=` filter.
   */
  pod?: string | undefined;
  /**
   * Optional exact `kubernetes.container_name` source filter (one entry from
   * the `sources` facet). Validated as a plausible k8s name and embedded as
   * an exact `:=` filter.
   */
  container?: string | undefined;
  /**
   * Optional CRI stream filter (`stdout` | `stderr`). Maps to a static exact
   * `stream:="…"` LogsQL filter.
   */
  stream?: LogStream | undefined;
  /**
   * Optional severity filter. Maps to a static case-insensitive
   * prefix-token LogsQL clause over the unstructured message text
   * (heuristic — see ADR-0020; false positives accepted).
   */
  level?: LogLevel | undefined;
  /**
   * Optional custom window start (unix epoch SECONDS). When BOTH `start`
   * and `end` are provided they define the query window and `range` is
   * ignored; otherwise `range` applies. The effective (possibly
   * org-retention-clamped) window is echoed back in the response
   * `start`/`end` fields.
   */
  start?: number | undefined;
  /**
   * Optional custom window end (unix epoch SECONDS). See `start`. May be
   * slightly in the future (client clock slack); it is clamped to "now".
   */
  end?: number | undefined;
  /** Maximum number of entries to return (clamped to 1..=1000, default 500). */
  limit?: number | undefined;
}

/** The query and header parameters of `listHarborGithubRunnerMetrics`. */
export interface MonitoringListHarborGithubRunnerMetricsOptions {
  range?: MetricsRange | undefined;
}

/** The query and header parameters of `listHfKeyValueCachLogs`. */
export interface MonitoringListHfKeyValueCachLogsOptions {
  range?: MetricsRange | undefined;
  /**
   * Optional free-text search term, matched against the log message.
   * Embedded as an escaped, case-insensitive LogsQL regex filter — never
   * raw query syntax. Interpreted according to `search_mode`.
   */
  search?: string | undefined;
  /**
   * How to interpret `search`: `text` (default, case-insensitive substring)
   * or `regex` (a validated RE2 pattern). Ignored when `search` is empty.
   */
  searchMode?: SearchMode | undefined;
  /**
   * Optional exact `kubernetes.pod_name` source filter (one entry from the
   * `sources` facet). Validated as a plausible k8s name and embedded as an
   * exact `:=` filter.
   */
  pod?: string | undefined;
  /**
   * Optional exact `kubernetes.container_name` source filter (one entry from
   * the `sources` facet). Validated as a plausible k8s name and embedded as
   * an exact `:=` filter.
   */
  container?: string | undefined;
  /**
   * Optional CRI stream filter (`stdout` | `stderr`). Maps to a static exact
   * `stream:="…"` LogsQL filter.
   */
  stream?: LogStream | undefined;
  /**
   * Optional severity filter. Maps to a static case-insensitive
   * prefix-token LogsQL clause over the unstructured message text
   * (heuristic — see ADR-0020; false positives accepted).
   */
  level?: LogLevel | undefined;
  /**
   * Optional custom window start (unix epoch SECONDS). When BOTH `start`
   * and `end` are provided they define the query window and `range` is
   * ignored; otherwise `range` applies. The effective (possibly
   * org-retention-clamped) window is echoed back in the response
   * `start`/`end` fields.
   */
  start?: number | undefined;
  /**
   * Optional custom window end (unix epoch SECONDS). See `start`. May be
   * slightly in the future (client clock slack); it is clamped to "now".
   */
  end?: number | undefined;
  /** Maximum number of entries to return (clamped to 1..=1000, default 500). */
  limit?: number | undefined;
}

/** The query and header parameters of `listHfKeyValueCachMetrics`. */
export interface MonitoringListHfKeyValueCachMetricsOptions {
  range?: MetricsRange | undefined;
}

/** The query and header parameters of `listKafkaServiceLogs`. */
export interface MonitoringListKafkaServiceLogsOptions {
  range?: MetricsRange | undefined;
  /**
   * Optional free-text search term, matched against the log message.
   * Embedded as an escaped, case-insensitive LogsQL regex filter — never
   * raw query syntax. Interpreted according to `search_mode`.
   */
  search?: string | undefined;
  /**
   * How to interpret `search`: `text` (default, case-insensitive substring)
   * or `regex` (a validated RE2 pattern). Ignored when `search` is empty.
   */
  searchMode?: SearchMode | undefined;
  /**
   * Optional exact `kubernetes.pod_name` source filter (one entry from the
   * `sources` facet). Validated as a plausible k8s name and embedded as an
   * exact `:=` filter.
   */
  pod?: string | undefined;
  /**
   * Optional exact `kubernetes.container_name` source filter (one entry from
   * the `sources` facet). Validated as a plausible k8s name and embedded as
   * an exact `:=` filter.
   */
  container?: string | undefined;
  /**
   * Optional CRI stream filter (`stdout` | `stderr`). Maps to a static exact
   * `stream:="…"` LogsQL filter.
   */
  stream?: LogStream | undefined;
  /**
   * Optional severity filter. Maps to a static case-insensitive
   * prefix-token LogsQL clause over the unstructured message text
   * (heuristic — see ADR-0020; false positives accepted).
   */
  level?: LogLevel | undefined;
  /**
   * Optional custom window start (unix epoch SECONDS). When BOTH `start`
   * and `end` are provided they define the query window and `range` is
   * ignored; otherwise `range` applies. The effective (possibly
   * org-retention-clamped) window is echoed back in the response
   * `start`/`end` fields.
   */
  start?: number | undefined;
  /**
   * Optional custom window end (unix epoch SECONDS). See `start`. May be
   * slightly in the future (client clock slack); it is clamped to "now".
   */
  end?: number | undefined;
  /** Maximum number of entries to return (clamped to 1..=1000, default 500). */
  limit?: number | undefined;
}

/** The query and header parameters of `listKafkaServiceMetrics`. */
export interface MonitoringListKafkaServiceMetricsOptions {
  range?: MetricsRange | undefined;
}

/** The query and header parameters of `listLogs`. */
export interface MonitoringListLogsOptions {
  range?: MetricsRange | undefined;
  /**
   * Optional free-text search term, matched against the log message.
   * Embedded as an escaped, case-insensitive LogsQL regex filter — never
   * raw query syntax. Interpreted according to `search_mode`.
   */
  search?: string | undefined;
  /**
   * How to interpret `search`: `text` (default, case-insensitive substring)
   * or `regex` (a validated RE2 pattern). Ignored when `search` is empty.
   */
  searchMode?: SearchMode | undefined;
  /**
   * Optional exact `kubernetes.pod_name` source filter (one entry from the
   * `sources` facet). Validated as a plausible k8s name and embedded as an
   * exact `:=` filter.
   */
  pod?: string | undefined;
  /**
   * Optional exact `kubernetes.container_name` source filter (one entry from
   * the `sources` facet). Validated as a plausible k8s name and embedded as
   * an exact `:=` filter.
   */
  container?: string | undefined;
  /**
   * Optional CRI stream filter (`stdout` | `stderr`). Maps to a static exact
   * `stream:="…"` LogsQL filter.
   */
  stream?: LogStream | undefined;
  /**
   * Optional severity filter. Maps to a static case-insensitive
   * prefix-token LogsQL clause over the unstructured message text
   * (heuristic — see ADR-0020; false positives accepted).
   */
  level?: LogLevel | undefined;
  /**
   * Optional custom window start (unix epoch SECONDS). When BOTH `start`
   * and `end` are provided they define the query window and `range` is
   * ignored; otherwise `range` applies. The effective (possibly
   * org-retention-clamped) window is echoed back in the response
   * `start`/`end` fields.
   */
  start?: number | undefined;
  /**
   * Optional custom window end (unix epoch SECONDS). See `start`. May be
   * slightly in the future (client clock slack); it is clamped to "now".
   */
  end?: number | undefined;
  /** Maximum number of entries to return (clamped to 1..=1000, default 500). */
  limit?: number | undefined;
}

/** The query and header parameters of `listManagedPostgresqlLogs`. */
export interface MonitoringListManagedPostgresqlLogsOptions {
  range?: MetricsRange | undefined;
  /**
   * Optional free-text search term, matched against the log message.
   * Embedded as an escaped, case-insensitive LogsQL regex filter — never
   * raw query syntax. Interpreted according to `search_mode`.
   */
  search?: string | undefined;
  /**
   * How to interpret `search`: `text` (default, case-insensitive substring)
   * or `regex` (a validated RE2 pattern). Ignored when `search` is empty.
   */
  searchMode?: SearchMode | undefined;
  /**
   * Optional exact `kubernetes.pod_name` source filter (one entry from the
   * `sources` facet). Validated as a plausible k8s name and embedded as an
   * exact `:=` filter.
   */
  pod?: string | undefined;
  /**
   * Optional exact `kubernetes.container_name` source filter (one entry from
   * the `sources` facet). Validated as a plausible k8s name and embedded as
   * an exact `:=` filter.
   */
  container?: string | undefined;
  /**
   * Optional CRI stream filter (`stdout` | `stderr`). Maps to a static exact
   * `stream:="…"` LogsQL filter.
   */
  stream?: LogStream | undefined;
  /**
   * Optional severity filter. Maps to a static case-insensitive
   * prefix-token LogsQL clause over the unstructured message text
   * (heuristic — see ADR-0020; false positives accepted).
   */
  level?: LogLevel | undefined;
  /**
   * Optional custom window start (unix epoch SECONDS). When BOTH `start`
   * and `end` are provided they define the query window and `range` is
   * ignored; otherwise `range` applies. The effective (possibly
   * org-retention-clamped) window is echoed back in the response
   * `start`/`end` fields.
   */
  start?: number | undefined;
  /**
   * Optional custom window end (unix epoch SECONDS). See `start`. May be
   * slightly in the future (client clock slack); it is clamped to "now".
   */
  end?: number | undefined;
  /** Maximum number of entries to return (clamped to 1..=1000, default 500). */
  limit?: number | undefined;
}

/** The query and header parameters of `listManagedPostgresqlMetrics`. */
export interface MonitoringListManagedPostgresqlMetricsOptions {
  range?: MetricsRange | undefined;
}

/** The query and header parameters of `listModelServingLogs`. */
export interface MonitoringListModelServingLogsOptions {
  range?: MetricsRange | undefined;
  /**
   * Optional free-text search term, matched against the log message.
   * Embedded as an escaped, case-insensitive LogsQL regex filter — never
   * raw query syntax. Interpreted according to `search_mode`.
   */
  search?: string | undefined;
  /**
   * How to interpret `search`: `text` (default, case-insensitive substring)
   * or `regex` (a validated RE2 pattern). Ignored when `search` is empty.
   */
  searchMode?: SearchMode | undefined;
  /**
   * Optional exact `kubernetes.pod_name` source filter (one entry from the
   * `sources` facet). Validated as a plausible k8s name and embedded as an
   * exact `:=` filter.
   */
  pod?: string | undefined;
  /**
   * Optional exact `kubernetes.container_name` source filter (one entry from
   * the `sources` facet). Validated as a plausible k8s name and embedded as
   * an exact `:=` filter.
   */
  container?: string | undefined;
  /**
   * Optional CRI stream filter (`stdout` | `stderr`). Maps to a static exact
   * `stream:="…"` LogsQL filter.
   */
  stream?: LogStream | undefined;
  /**
   * Optional severity filter. Maps to a static case-insensitive
   * prefix-token LogsQL clause over the unstructured message text
   * (heuristic — see ADR-0020; false positives accepted).
   */
  level?: LogLevel | undefined;
  /**
   * Optional custom window start (unix epoch SECONDS). When BOTH `start`
   * and `end` are provided they define the query window and `range` is
   * ignored; otherwise `range` applies. The effective (possibly
   * org-retention-clamped) window is echoed back in the response
   * `start`/`end` fields.
   */
  start?: number | undefined;
  /**
   * Optional custom window end (unix epoch SECONDS). See `start`. May be
   * slightly in the future (client clock slack); it is clamped to "now".
   */
  end?: number | undefined;
  /** Maximum number of entries to return (clamped to 1..=1000, default 500). */
  limit?: number | undefined;
}

/** The query and header parameters of `listModelServingMetrics`. */
export interface MonitoringListModelServingMetricsOptions {
  range?: MetricsRange | undefined;
}

/** The query and header parameters of `listNextflowRunLogs`. */
export interface MonitoringListNextflowRunLogsOptions {
  range?: MetricsRange | undefined;
  /**
   * Optional free-text search term, matched against the log message.
   * Embedded as an escaped, case-insensitive LogsQL regex filter — never
   * raw query syntax. Interpreted according to `search_mode`.
   */
  search?: string | undefined;
  /**
   * How to interpret `search`: `text` (default, case-insensitive substring)
   * or `regex` (a validated RE2 pattern). Ignored when `search` is empty.
   */
  searchMode?: SearchMode | undefined;
  /**
   * Optional exact `kubernetes.pod_name` source filter (one entry from the
   * `sources` facet). Validated as a plausible k8s name and embedded as an
   * exact `:=` filter.
   */
  pod?: string | undefined;
  /**
   * Optional exact `kubernetes.container_name` source filter (one entry from
   * the `sources` facet). Validated as a plausible k8s name and embedded as
   * an exact `:=` filter.
   */
  container?: string | undefined;
  /**
   * Optional CRI stream filter (`stdout` | `stderr`). Maps to a static exact
   * `stream:="…"` LogsQL filter.
   */
  stream?: LogStream | undefined;
  /**
   * Optional severity filter. Maps to a static case-insensitive
   * prefix-token LogsQL clause over the unstructured message text
   * (heuristic — see ADR-0020; false positives accepted).
   */
  level?: LogLevel | undefined;
  /**
   * Optional custom window start (unix epoch SECONDS). When BOTH `start`
   * and `end` are provided they define the query window and `range` is
   * ignored; otherwise `range` applies. The effective (possibly
   * org-retention-clamped) window is echoed back in the response
   * `start`/`end` fields.
   */
  start?: number | undefined;
  /**
   * Optional custom window end (unix epoch SECONDS). See `start`. May be
   * slightly in the future (client clock slack); it is clamped to "now".
   */
  end?: number | undefined;
  /** Maximum number of entries to return (clamped to 1..=1000, default 500). */
  limit?: number | undefined;
  /**
   * Only the pods of this role: `head` (the `nextflow run` console output),
   * `task` or `cleanup`. Omitted: every pod of the run.
   */
  role?: NextflowPodRole | undefined;
}

/** The query and header parameters of `retrieveOverview`. */
export interface MonitoringRetrieveOverviewOptions {
  range?: MetricsRange | undefined;
}

/** The monitoring operations, reached through the client's `monitoring`. */
export class Monitoring {
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * Get metrics for an AI agent — the routing pod and every capability it dispatches to.
   *
   * One target covering several pods on purpose: an agent is a routing pod plus one per
   * capability, and a dashboard showing only the router would describe the part that does
   * the least. The series are named after the agent and its capabilities rather than after
   * pods, so the legend reads like the Capabilities tab.
   *
   * There is deliberately no matching `/logs` route: an agent's log lines carry the tool
   * names, dispatch decisions and preamble fragments that are our machinery rather than
   * anything the person who owns the agent can act on.
   */
  public listAiAgentMetrics(
    organizationId: string,
    agentId: string,
    options?: MonitoringListAiAgentMetricsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ResourceMetricsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/monitoring/ai-agents/{agent_id}/metrics"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("agent_id", agentId, "simple", false);
    request.setQueryParam("range", options?.range);
    return request.send(
      this.requestCtx,
      ResourceMetricsResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Get historical logs for an Airflow environment's component pods
   * (api-server/scheduler/dag-processor/triggerer/db-migrate). Task pods are
   * out of scope — see `MonitoringTarget::AirflowEnvironment`.
   */
  public listAirflowLogs(
    organizationId: string,
    instanceId: string,
    options?: MonitoringListAirflowLogsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ResourceLogsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/monitoring/airflows/{instance_id}/logs"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    request.setQueryParam("range", options?.range);
    request.setQueryParam("search", options?.search);
    request.setQueryParam("search_mode", options?.searchMode);
    request.setQueryParam("pod", options?.pod);
    request.setQueryParam("container", options?.container);
    request.setQueryParam("stream", options?.stream);
    request.setQueryParam("level", options?.level);
    request.setQueryParam("start", options?.start);
    request.setQueryParam("end", options?.end);
    request.setQueryParam("limit", options?.limit);
    return request.send(
      this.requestCtx,
      ResourceLogsResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Get the Bifrost data-consumption audit event feed (paginated, newest
   * first). Restricted to organization editors/admins — the per-event feed
   * names who touched sensitive data (mirrors `get_monitoring_logs`'s gate).
   *
   * Await it for the first page, or iterate it with `for await` over every item of every
   * page, fetched on demand.
   */
  public listBifrostEvents(
    organizationId: string,
    options?: MonitoringListBifrostEventsOptions,
    requestOptions?: RequestOptions
  ): PagePromise<BifrostEventsResponse, BifrostEventDto> {
    return new PagePromise<BifrostEventsResponse, BifrostEventDto>(
      {
        style: "cursor",
        items: (page) => page.events,
        nextCursor: (page) => page.nextCursor,
        fetch: (cursor) =>
          this.#listBifrostEvents(
            organizationId,
            cursor === undefined ? options : { ...options, cursor: cursor },
            requestOptions
          ),
      },
      options?.cursor
    );
  }

  #listBifrostEvents(
    organizationId: string,
    options?: MonitoringListBifrostEventsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<BifrostEventsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/monitoring/bifrost/events"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("range", options?.range);
    request.setQueryParam("search", options?.search);
    request.setQueryParam("protocol", options?.protocol);
    request.setQueryParam("status", options?.status);
    request.setQueryParam("cursor", options?.cursor);
    request.setQueryParam("limit", options?.limit);
    return request.send(
      this.requestCtx,
      BifrostEventsResponseSerializer.parse,
      requestOptions
    );
  }

  /** Get Bifrost data-consumption KPI aggregates for an organization. */
  public retrieveBifrostOverview(
    organizationId: string,
    options?: MonitoringRetrieveBifrostOverviewOptions,
    requestOptions?: RequestOptions
  ): APIPromise<BifrostOverviewResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/monitoring/bifrost/overview"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("range", options?.range);
    return request.send(
      this.requestCtx,
      BifrostOverviewResponseSerializer.parse,
      requestOptions
    );
  }

  /** Get Bifrost data-consumption volume over time, broken down by protocol. */
  public listBifrostTimeseries(
    organizationId: string,
    options: MonitoringListBifrostTimeseriesOptions,
    requestOptions?: RequestOptions
  ): APIPromise<BifrostTimeseriesResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/monitoring/bifrost/timeseries"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("range", options?.range);
    request.setQueryParam("metric", options.metric);
    return request.send(
      this.requestCtx,
      BifrostTimeseriesResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Get Bifrost data-consumption top-N breakdown by table, principal,
   * protocol, or sensitivity tier.
   *
   * `dimension=tier` is NOT a LogsQL grouping (Bifrost events carry no
   * sensitivity tier — classification lives in Console/Vauban, not Bifrost):
   * this handler runs the `table` grouping and joins each table's tier from
   * `table_classifications_service` at read time (ADR-0022), bucketing any
   * table with no classification row as `"unclassified"` — never fabricated.
   */
  public retrieveBifrostTop(
    organizationId: string,
    options: MonitoringRetrieveBifrostTopOptions,
    requestOptions?: RequestOptions
  ): APIPromise<BifrostTopResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/monitoring/bifrost/top"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("range", options?.range);
    request.setQueryParam("dimension", options.dimension);
    return request.send(
      this.requestCtx,
      BifrostTopResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Get historical logs for a Compute Dock (all its pods in the org namespace).
   *
   * Ownership check is copied verbatim from the metrics twin; scoping filters by
   * the harbor's workload namespace and the
   * `hyperfluid.nudibranches.tech/compute-dock` pod label.
   */
  public listComputeDockLogs(
    organizationId: string,
    computeDockId: string,
    options?: MonitoringListComputeDockLogsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ResourceLogsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/monitoring/compute-docks/{compute_dock_id}/logs"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("compute_dock_id", computeDockId, "simple", false);
    request.setQueryParam("range", options?.range);
    request.setQueryParam("search", options?.search);
    request.setQueryParam("search_mode", options?.searchMode);
    request.setQueryParam("pod", options?.pod);
    request.setQueryParam("container", options?.container);
    request.setQueryParam("stream", options?.stream);
    request.setQueryParam("level", options?.level);
    request.setQueryParam("start", options?.start);
    request.setQueryParam("end", options?.end);
    request.setQueryParam("limit", options?.limit);
    return request.send(
      this.requestCtx,
      ResourceLogsResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Get historical resource metrics for a Compute Dock.
   *
   * A dock spans many pods (login, REST API, slurmctld, worker `slurmd`), all
   * stamped with the `hyperfluid.nudibranches.tech/compute-dock` pod label; the
   * PromQL panels join series against that label in the org namespace.
   */
  public listComputeDockMetrics(
    organizationId: string,
    computeDockId: string,
    options?: MonitoringListComputeDockMetricsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ResourceMetricsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/monitoring/compute-docks/{compute_dock_id}/metrics"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("compute_dock_id", computeDockId, "simple", false);
    request.setQueryParam("range", options?.range);
    return request.send(
      this.requestCtx,
      ResourceMetricsResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * List the metric names a container app exposes.
   *
   * Names come from the app's own `spec.metrics` endpoint, as collected by the
   * `tenant-apps` scrape job. Empty when the app declares no metrics endpoint or
   * has not been scraped in the window.
   */
  public listContainerAppCustomMetricsNames(
    organizationId: string,
    appId: string,
    options?: MonitoringListContainerAppCustomMetricsNamesOptions,
    requestOptions?: RequestOptions
  ): APIPromise<CustomMetricNamesResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/monitoring/container-apps/{app_id}/custom-metrics/names"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("app_id", appId, "simple", false);
    request.setQueryParam("range", options?.range);
    return request.send(
      this.requestCtx,
      CustomMetricNamesResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Run a PromQL query over a container app's own custom metrics.
   *
   * This is the one place a caller-written PromQL expression reaches the metrics
   * store (ADR-0051). It cannot read anything but this app's series: the store
   * applies `{job="tenant-apps",namespace=…,container_app=…}` to every selector
   * of the query. Malformed PromQL is a 400 carrying the store's message.
   */
  public customMetricsQueryContainerApp(
    organizationId: string,
    appId: string,
    customMetricsQueryRequest: CustomMetricsQueryRequest,
    requestOptions?: RequestOptions
  ): APIPromise<CustomMetricsQueryResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/monitoring/container-apps/{app_id}/custom-metrics/query"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("app_id", appId, "simple", false);
    request.setBody(
      CustomMetricsQueryRequestSerializer.serialize(customMetricsQueryRequest)
    );
    return request.send(
      this.requestCtx,
      CustomMetricsQueryResponseSerializer.parse,
      requestOptions
    );
  }

  /** Get historical logs for a container app deployment. */
  public listContainerAppLogs(
    organizationId: string,
    appId: string,
    options?: MonitoringListContainerAppLogsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ResourceLogsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/monitoring/container-apps/{app_id}/logs"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("app_id", appId, "simple", false);
    request.setQueryParam("range", options?.range);
    request.setQueryParam("search", options?.search);
    request.setQueryParam("search_mode", options?.searchMode);
    request.setQueryParam("pod", options?.pod);
    request.setQueryParam("container", options?.container);
    request.setQueryParam("stream", options?.stream);
    request.setQueryParam("level", options?.level);
    request.setQueryParam("start", options?.start);
    request.setQueryParam("end", options?.end);
    request.setQueryParam("limit", options?.limit);
    return request.send(
      this.requestCtx,
      ResourceLogsResponseSerializer.parse,
      requestOptions
    );
  }

  /** Get metrics for a container app deployment. */
  public listContainerAppMetrics(
    organizationId: string,
    appId: string,
    options?: MonitoringListContainerAppMetricsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ResourceMetricsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/monitoring/container-apps/{app_id}/metrics"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("app_id", appId, "simple", false);
    request.setQueryParam("range", options?.range);
    return request.send(
      this.requestCtx,
      ResourceMetricsResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Current fill of each persistent volume of a container app, from the
   * kubelet's volume stats — the "how full is my disk" figure the Environment
   * tab shows beside every `spec.persistence` entry.
   *
   * Claims are addressed by their exact name (`<app>-<volume>`, the operator's
   * naming, shared through `hf_lib_domain_caas::persistence`) rather than by a
   * label join, so an app whose slug is a prefix of another's never picks up
   * the neighbour's volume. A volume without a recent sample — the kubelet only
   * reports a claim while a pod has it mounted, so a stopped app goes quiet —
   * comes back with `null` figures; a metrics-store failure is a 5xx, never a
   * row of nulls.
   */
  public listContainerAppVolumes(
    organizationId: string,
    appId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ContainerAppVolumesResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/monitoring/container-apps/{app_id}/volumes"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("app_id", appId, "simple", false);
    return request.send(
      this.requestCtx,
      ContainerAppVolumesResponseSerializer.parse,
      requestOptions
    );
  }

  /** Get historical logs for a Trino data dock (its whole dedicated namespace). */
  public listDataDockLogs(
    organizationId: string,
    dataDockId: string,
    options?: MonitoringListDataDockLogsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ResourceLogsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/monitoring/data-docks/{data_dock_id}/logs"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("data_dock_id", dataDockId, "simple", false);
    request.setQueryParam("range", options?.range);
    request.setQueryParam("search", options?.search);
    request.setQueryParam("search_mode", options?.searchMode);
    request.setQueryParam("pod", options?.pod);
    request.setQueryParam("container", options?.container);
    request.setQueryParam("stream", options?.stream);
    request.setQueryParam("level", options?.level);
    request.setQueryParam("start", options?.start);
    request.setQueryParam("end", options?.end);
    request.setQueryParam("limit", options?.limit);
    return request.send(
      this.requestCtx,
      ResourceLogsResponseSerializer.parse,
      requestOptions
    );
  }

  /** Get metrics for a Trino data dock. */
  public listDataDockMetrics(
    organizationId: string,
    dataDockId: string,
    options?: MonitoringListDataDockMetricsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ResourceMetricsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/monitoring/data-docks/{data_dock_id}/metrics"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("data_dock_id", dataDockId, "simple", false);
    request.setQueryParam("range", options?.range);
    return request.send(
      this.requestCtx,
      ResourceMetricsResponseSerializer.parse,
      requestOptions
    );
  }

  /** Get historical logs for a dev workstation. */
  public listDevWorkstationLogs(
    organizationId: string,
    workstationId: string,
    options?: MonitoringListDevWorkstationLogsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ResourceLogsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/monitoring/dev-workstations/{workstation_id}/logs"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("workstation_id", workstationId, "simple", false);
    request.setQueryParam("range", options?.range);
    request.setQueryParam("search", options?.search);
    request.setQueryParam("search_mode", options?.searchMode);
    request.setQueryParam("pod", options?.pod);
    request.setQueryParam("container", options?.container);
    request.setQueryParam("stream", options?.stream);
    request.setQueryParam("level", options?.level);
    request.setQueryParam("start", options?.start);
    request.setQueryParam("end", options?.end);
    request.setQueryParam("limit", options?.limit);
    return request.send(
      this.requestCtx,
      ResourceLogsResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Get historical resource metrics for a dev workstation.
   *
   * Distinct from the owner-only live `/api/dev/workstations/{id}/metrics`
   * endpoint: this serves the same PromQL-backed panel set as every other
   * monitoring resource, scoped to the workstation's single pod.
   */
  public listDevWorkstationMetrics(
    organizationId: string,
    workstationId: string,
    options?: MonitoringListDevWorkstationMetricsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ResourceMetricsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/monitoring/dev-workstations/{workstation_id}/metrics"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("workstation_id", workstationId, "simple", false);
    request.setQueryParam("range", options?.range);
    return request.send(
      this.requestCtx,
      ResourceMetricsResponseSerializer.parse,
      requestOptions
    );
  }

  /** Report on the latest template-setup-script run of a dev workstation. */
  public retrieveDevWorkstationSetupReport(
    organizationId: string,
    workstationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<DevWorkstationSetupReportResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/monitoring/dev-workstations/{workstation_id}/setup-report"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("workstation_id", workstationId, "simple", false);
    return request.send(
      this.requestCtx,
      DevWorkstationSetupReportResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Get aggregated egress flows for one CI Farm runner pool.
   *
   * The `dropped` rows are the product point: a runner runs behind a
   * default-deny egress policy, and a destination that is not allow-listed does
   * not fail fast — DNS resolves, the TCP connect blackholes, and the workflow
   * step burns its connect timeout (five minutes per attempt) before saying
   * anything useful. This endpoint is how that becomes visible, and a `fqdn`
   * row is directly actionable: adding it to the pool's `extra_egress_fqdns`
   * (`PATCH` on the pool) re-renders the CiliumNetworkPolicy.
   *
   * A pool that has not run anything yet answers **200 with an empty list** —
   * there is simply nothing in the relay's window for it.
   */
  public listHarborGithubRunnerEgressFlows(
    organizationId: string,
    harborId: string,
    name: string,
    options?: MonitoringListHarborGithubRunnerEgressFlowsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<GithubRunnerPoolEgressFlowsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/monitoring/harbors/{harbor_id}/github-runners/{name}/egress-flows"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("name", name);
    request.setQueryParam("since_secs", options?.sinceSecs);
    request.setQueryParam("verdict", options?.verdict);
    return request.send(
      this.requestCtx,
      GithubRunnerPoolEgressFlowsResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Get logs for one CI Farm runner pool.
   *
   * Scoped to the pool, not to its namespace: the log filter matches the
   * `hyperfluid.io/github-runner` pod label, so a sibling pool sharing the
   * namespace contributes nothing.
   *
   * Same provisioning rule as the metrics sibling — a pool whose runners have
   * not started yet answers **200 with an empty entry list** rather than 404, so
   * the logs tab renders its empty state while the pool provisions.
   */
  public listHarborGithubRunnerLogs(
    organizationId: string,
    harborId: string,
    name: string,
    options?: MonitoringListHarborGithubRunnerLogsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ResourceLogsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/monitoring/harbors/{harbor_id}/github-runners/{name}/logs"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("name", name);
    request.setQueryParam("range", options?.range);
    request.setQueryParam("search", options?.search);
    request.setQueryParam("search_mode", options?.searchMode);
    request.setQueryParam("pod", options?.pod);
    request.setQueryParam("container", options?.container);
    request.setQueryParam("stream", options?.stream);
    request.setQueryParam("level", options?.level);
    request.setQueryParam("start", options?.start);
    request.setQueryParam("end", options?.end);
    request.setQueryParam("limit", options?.limit);
    return request.send(
      this.requestCtx,
      ResourceLogsResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Get metrics for one CI Farm runner pool.
   *
   * A pool that exists but is still provisioning answers **200 with every panel
   * present and each `series` empty**, not 404 and not 500: the panel grid is
   * rendered from the catalog, so an empty chart grid is the honest rendering
   * of "no data yet" and it is the same grid that fills in once ARC's listener
   * comes online. A pool that does not exist, or belongs to another harbor or
   * another organization, is a 404.
   */
  public listHarborGithubRunnerMetrics(
    organizationId: string,
    harborId: string,
    name: string,
    options?: MonitoringListHarborGithubRunnerMetricsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ResourceMetricsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/monitoring/harbors/{harbor_id}/github-runners/{name}/metrics"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("name", name);
    request.setQueryParam("range", options?.range);
    return request.send(
      this.requestCtx,
      ResourceMetricsResponseSerializer.parse,
      requestOptions
    );
  }

  /** Get historical logs for a Valkey cache (HfKeyValueCache). */
  public listHfKeyValueCachLogs(
    organizationId: string,
    cacheId: string,
    options?: MonitoringListHfKeyValueCachLogsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ResourceLogsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/monitoring/hf-key-value-caches/{cache_id}/logs"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("cache_id", cacheId, "simple", false);
    request.setQueryParam("range", options?.range);
    request.setQueryParam("search", options?.search);
    request.setQueryParam("search_mode", options?.searchMode);
    request.setQueryParam("pod", options?.pod);
    request.setQueryParam("container", options?.container);
    request.setQueryParam("stream", options?.stream);
    request.setQueryParam("level", options?.level);
    request.setQueryParam("start", options?.start);
    request.setQueryParam("end", options?.end);
    request.setQueryParam("limit", options?.limit);
    return request.send(
      this.requestCtx,
      ResourceLogsResponseSerializer.parse,
      requestOptions
    );
  }

  /** Get metrics for a Valkey cache (HfKeyValueCache). */
  public listHfKeyValueCachMetrics(
    organizationId: string,
    cacheId: string,
    options?: MonitoringListHfKeyValueCachMetricsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ResourceMetricsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/monitoring/hf-key-value-caches/{cache_id}/metrics"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("cache_id", cacheId, "simple", false);
    request.setQueryParam("range", options?.range);
    return request.send(
      this.requestCtx,
      ResourceMetricsResponseSerializer.parse,
      requestOptions
    );
  }

  /** Get historical logs for a Kafka service. */
  public listKafkaServiceLogs(
    organizationId: string,
    kafkaServiceId: string,
    options?: MonitoringListKafkaServiceLogsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ResourceLogsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/monitoring/kafka-services/{kafka_service_id}/logs"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("kafka_service_id", kafkaServiceId, "simple", false);
    request.setQueryParam("range", options?.range);
    request.setQueryParam("search", options?.search);
    request.setQueryParam("search_mode", options?.searchMode);
    request.setQueryParam("pod", options?.pod);
    request.setQueryParam("container", options?.container);
    request.setQueryParam("stream", options?.stream);
    request.setQueryParam("level", options?.level);
    request.setQueryParam("start", options?.start);
    request.setQueryParam("end", options?.end);
    request.setQueryParam("limit", options?.limit);
    return request.send(
      this.requestCtx,
      ResourceLogsResponseSerializer.parse,
      requestOptions
    );
  }

  /** Get metrics for a Kafka service. */
  public listKafkaServiceMetrics(
    organizationId: string,
    kafkaServiceId: string,
    options?: MonitoringListKafkaServiceMetricsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ResourceMetricsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/monitoring/kafka-services/{kafka_service_id}/metrics"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("kafka_service_id", kafkaServiceId, "simple", false);
    request.setQueryParam("range", options?.range);
    return request.send(
      this.requestCtx,
      ResourceMetricsResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Get org-level logs across all of the organization's namespaces.
   *
   * Restricted to organization editors/admins: viewers keep the per-resource
   * logs tabs, but the org-wide view spans every namespace (including the CNPG
   * pods) and is refused outright for non-editors instead of redacted.
   */
  public listLogs(
    organizationId: string,
    options?: MonitoringListLogsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ResourceLogsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/monitoring/logs"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("range", options?.range);
    request.setQueryParam("search", options?.search);
    request.setQueryParam("search_mode", options?.searchMode);
    request.setQueryParam("pod", options?.pod);
    request.setQueryParam("container", options?.container);
    request.setQueryParam("stream", options?.stream);
    request.setQueryParam("level", options?.level);
    request.setQueryParam("start", options?.start);
    request.setQueryParam("end", options?.end);
    request.setQueryParam("limit", options?.limit);
    return request.send(
      this.requestCtx,
      ResourceLogsResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Get historical logs for a managed PostgreSQL instance.
   *
   * Sensitive-line parity with the live SSE path: non-editor members get the
   * same `is_sensitive_postgres_log` redaction the streaming endpoint applies.
   */
  public listManagedPostgresqlLogs(
    organizationId: string,
    instanceId: string,
    options?: MonitoringListManagedPostgresqlLogsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ResourceLogsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/monitoring/managed-postgresqls/{instance_id}/logs"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    request.setQueryParam("range", options?.range);
    request.setQueryParam("search", options?.search);
    request.setQueryParam("search_mode", options?.searchMode);
    request.setQueryParam("pod", options?.pod);
    request.setQueryParam("container", options?.container);
    request.setQueryParam("stream", options?.stream);
    request.setQueryParam("level", options?.level);
    request.setQueryParam("start", options?.start);
    request.setQueryParam("end", options?.end);
    request.setQueryParam("limit", options?.limit);
    return request.send(
      this.requestCtx,
      ResourceLogsResponseSerializer.parse,
      requestOptions
    );
  }

  /** Get metrics for a managed PostgreSQL instance. */
  public listManagedPostgresqlMetrics(
    organizationId: string,
    instanceId: string,
    options?: MonitoringListManagedPostgresqlMetricsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ResourceMetricsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/monitoring/managed-postgresqls/{instance_id}/metrics"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    request.setQueryParam("range", options?.range);
    return request.send(
      this.requestCtx,
      ResourceMetricsResponseSerializer.parse,
      requestOptions
    );
  }

  /** Get historical logs for a model serving deployment. */
  public listModelServingLogs(
    organizationId: string,
    name: string,
    options?: MonitoringListModelServingLogsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ResourceLogsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/monitoring/model-servings/{name}/logs"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setPathParam("name", name);
    request.setQueryParam("range", options?.range);
    request.setQueryParam("search", options?.search);
    request.setQueryParam("search_mode", options?.searchMode);
    request.setQueryParam("pod", options?.pod);
    request.setQueryParam("container", options?.container);
    request.setQueryParam("stream", options?.stream);
    request.setQueryParam("level", options?.level);
    request.setQueryParam("start", options?.start);
    request.setQueryParam("end", options?.end);
    request.setQueryParam("limit", options?.limit);
    return request.send(
      this.requestCtx,
      ResourceLogsResponseSerializer.parse,
      requestOptions
    );
  }

  /** Get metrics for a model serving deployment. */
  public listModelServingMetrics(
    organizationId: string,
    name: string,
    options?: MonitoringListModelServingMetricsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ResourceMetricsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/monitoring/model-servings/{name}/metrics"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setPathParam("name", name);
    request.setQueryParam("range", options?.range);
    return request.send(
      this.requestCtx,
      ResourceMetricsResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Get the logs of one Nextflow run: its head, its task pods (including the
   * ones Nextflow already deleted) and its cleanup Job.
   *
   * A run whose head has not been scheduled yet (no task namespace on its CR)
   * answers **200 with an empty entry list**, so the Logs tab shows its empty
   * state instead of an error while the run is queued.
   */
  public listNextflowRunLogs(
    organizationId: string,
    nextflowId: string,
    runId: string,
    options?: MonitoringListNextflowRunLogsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ResourceLogsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/monitoring/nextflows/{nextflow_id}/runs/{run_id}/logs"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("nextflow_id", nextflowId, "simple", false);
    request.setStyledPathParam("run_id", runId, "simple", false);
    request.setQueryParam("range", options?.range);
    request.setQueryParam("search", options?.search);
    request.setQueryParam("search_mode", options?.searchMode);
    request.setQueryParam("pod", options?.pod);
    request.setQueryParam("container", options?.container);
    request.setQueryParam("stream", options?.stream);
    request.setQueryParam("level", options?.level);
    request.setQueryParam("start", options?.start);
    request.setQueryParam("end", options?.end);
    request.setQueryParam("limit", options?.limit);
    request.setQueryParam("role", options?.role);
    return request.send(
      this.requestCtx,
      ResourceLogsResponseSerializer.parse,
      requestOptions
    );
  }

  /** Get org-level monitoring overview. */
  public retrieveOverview(
    organizationId: string,
    options?: MonitoringRetrieveOverviewOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ResourceMetricsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/monitoring/overview"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("range", options?.range);
    return request.send(
      this.requestCtx,
      ResourceMetricsResponseSerializer.parse,
      requestOptions
    );
  }
}
