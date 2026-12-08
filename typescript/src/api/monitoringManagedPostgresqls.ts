// this file is @generated

import type { LogLevel } from "../models/logLevel.js";
import type { LogStream } from "../models/logStream.js";
import type { LogsInclude } from "../models/logsInclude.js";
import type { MetricsRange } from "../models/metricsRange.js";
import {
  type ResourceLogsResponse,
  ResourceLogsResponseSerializer,
} from "../models/resourceLogsResponse.js";
import {
  type ResourceMetricsResponse,
  ResourceMetricsResponseSerializer,
} from "../models/resourceMetricsResponse.js";
import type { SearchMode } from "../models/searchMode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `listLogs`. */
export interface MonitoringManagedPostgresqlsListLogsOptions {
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
   * Optional custom window start (unix epoch SECONDS, 1970 to the year
   * 3000). When BOTH `start` and `end` are provided they define the query
   * window and `range` is ignored; otherwise `range` applies. The effective
   * (possibly org-retention-clamped) window is echoed back in the response
   * `start`/`end` fields.
   */
  start?: number | undefined;
  /**
   * Optional custom window end (unix epoch SECONDS). See `start`. The window
   * is fitted: read up to now, to its newest 30 days, at least a minute.
   */
  end?: number | undefined;
  /** Maximum number of entries to return (clamped to 1..=1000, default 500). */
  limit?: number | undefined;
  /**
   * Which parts of the answer to compute: `all` (default), `entries` (one
   * query; `sources` and `histogram` are empty and `skipped`) or `facets`
   * (the two facet queries; `entries` is empty and `skipped`). The answer's
   * `parts` field says what each part holds (ADR-0064 §4.1).
   */
  include?: LogsInclude | undefined;
}

/** The query and header parameters of `listMetrics`. */
export interface MonitoringManagedPostgresqlsListMetricsOptions {
  /** Trailing window ending now (default `1h`). Not combined with `from`/`to`. */
  range?: MetricsRange | undefined;
  /** Start of an explicit window, RFC 3339. Given with `to`. */
  from?: Date | undefined;
  /**
   * End of an explicit window, RFC 3339, after `from`. The window is fitted
   * (read up to now, its newest 30 days, at least one step) and echoed.
   */
  to?: Date | undefined;
}

/**
 * The monitoring managed postgresqls operations, reached through the client's `monitoring.managedPostgresqls`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class MonitoringManagedPostgresqls {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * Get historical logs for a managed PostgreSQL instance.
   *
   * Sensitive-line parity with the live SSE path: non-editor members get the
   * same `is_sensitive_postgres_log` redaction the streaming endpoint applies.
   */
  public listLogs(
    organizationId: string,
    instanceId: string,
    options?: MonitoringManagedPostgresqlsListLogsOptions,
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
    request.setQueryParam("include", options?.include);
    return request.send(
      this.requestCtx,
      ResourceLogsResponseSerializer.parse,
      requestOptions
    );
  }

  /** Get metrics for a managed PostgreSQL instance. */
  public listMetrics(
    organizationId: string,
    instanceId: string,
    options?: MonitoringManagedPostgresqlsListMetricsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ResourceMetricsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/monitoring/managed-postgresqls/{instance_id}/metrics"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    request.setQueryParam("range", options?.range);
    request.setQueryParam("from", options?.from);
    request.setQueryParam("to", options?.to);
    return request.send(
      this.requestCtx,
      ResourceMetricsResponseSerializer.parse,
      requestOptions
    );
  }
}
