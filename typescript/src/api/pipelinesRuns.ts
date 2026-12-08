// this file is @generated

import {
  type GetRunResponse,
  GetRunResponseSerializer,
} from "../models/getRunResponse.js";
import {
  type ListRunsResponse,
  ListRunsResponseSerializer,
} from "../models/listRunsResponse.js";
import type { LogLevel } from "../models/logLevel.js";
import type { LogStream } from "../models/logStream.js";
import type { LogsInclude } from "../models/logsInclude.js";
import type { MetricsRange } from "../models/metricsRange.js";
import {
  type ResourceLogsResponse,
  ResourceLogsResponseSerializer,
} from "../models/resourceLogsResponse.js";
import type { SearchMode } from "../models/searchMode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `listLogs`. */
export interface PipelinesRunsListLogsOptions {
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

/**
 * The pipelines runs operations, reached through the client's `pipelines.runs`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class PipelinesRuns {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs`. */
  public list(
    organizationId: string,
    pipelineId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ListRunsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("pipeline_id", pipelineId, "simple", false);
    return request.send(
      this.requestCtx,
      ListRunsResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs/{run_id}`. */
  public retrieve(
    organizationId: string,
    pipelineId: string,
    runId: string,
    requestOptions?: RequestOptions
  ): APIPromise<GetRunResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs/{run_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("pipeline_id", pipelineId, "simple", false);
    request.setStyledPathParam("run_id", runId, "simple", false);
    return request.send(this.requestCtx, GetRunResponseSerializer.parse, requestOptions);
  }

  /**
   * List the logs of one pipeline run, newest first.
   *
   * Scoped to the pod that executed the run, so the `pod` query parameter is
   * accepted (the shared logs parameter set) but **ignored** — the run already
   * pins exactly one pod. `search`, `level`, `container`, `stream` and `limit`
   * all apply. The query window defaults to the run's own span, so no `range`
   * or `start`/`end` is needed to read an old run; supplying both `start` and
   * `end` overrides it.
   */
  public listLogs(
    organizationId: string,
    pipelineId: string,
    runId: string,
    options?: PipelinesRunsListLogsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ResourceLogsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs/{run_id}/logs"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("pipeline_id", pipelineId, "simple", false);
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
    request.setQueryParam("include", options?.include);
    return request.send(
      this.requestCtx,
      ResourceLogsResponseSerializer.parse,
      requestOptions
    );
  }
}
