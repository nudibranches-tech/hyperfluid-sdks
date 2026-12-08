// this file is @generated

import {
  type GithubRunnerPoolEgressFlowsResponse,
  GithubRunnerPoolEgressFlowsResponseSerializer,
} from "../models/githubRunnerPoolEgressFlowsResponse.js";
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

/** The query and header parameters of `listEgressFlows`. */
export interface MonitoringHarborsGithubRunnersListEgressFlowsOptions {
  /**
   * Lookback window in seconds. Default 900 (15 min), clamped to
   * [`MAX_SINCE_SECS`].
   */
  sinceSecs?: number | undefined;
  /** `all` (default) | `forwarded` | `dropped`. Any other value is a 400. */
  verdict?: string | undefined;
}

/** The query and header parameters of `listLogs`. */
export interface MonitoringHarborsGithubRunnersListLogsOptions {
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
export interface MonitoringHarborsGithubRunnersListMetricsOptions {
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
 * The monitoring harbors github runners operations, reached through the client's `monitoring.harbors.githubRunners`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class MonitoringHarborsGithubRunners {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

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
  public listEgressFlows(
    organizationId: string,
    harborId: string,
    name: string,
    options?: MonitoringHarborsGithubRunnersListEgressFlowsOptions,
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
  public listLogs(
    organizationId: string,
    harborId: string,
    name: string,
    options?: MonitoringHarborsGithubRunnersListLogsOptions,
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
    request.setQueryParam("include", options?.include);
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
  public listMetrics(
    organizationId: string,
    harborId: string,
    name: string,
    options?: MonitoringHarborsGithubRunnersListMetricsOptions,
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
    request.setQueryParam("from", options?.from);
    request.setQueryParam("to", options?.to);
    return request.send(
      this.requestCtx,
      ResourceMetricsResponseSerializer.parse,
      requestOptions
    );
  }
}
