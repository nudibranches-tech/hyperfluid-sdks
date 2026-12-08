// this file is @generated

import {
  type ContainerAppVolumesResponse,
  ContainerAppVolumesResponseSerializer,
} from "../models/containerAppVolumesResponse.js";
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
import { MonitoringContainerAppsCustomMetrics } from "./monitoringContainerAppsCustomMetrics.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `listLogs`. */
export interface MonitoringContainerAppsListLogsOptions {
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
export interface MonitoringContainerAppsListMetricsOptions {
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
 * The monitoring container apps operations, reached through the client's `monitoring.containerApps`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class MonitoringContainerApps {
  private _customMetrics?: MonitoringContainerAppsCustomMetrics;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The custom metrics operations. */
  public get customMetrics(): MonitoringContainerAppsCustomMetrics {
    this._customMetrics ??= new MonitoringContainerAppsCustomMetrics(this.requestCtx);
    return this._customMetrics;
  }

  /** Get historical logs for a container app deployment. */
  public listLogs(
    organizationId: string,
    appId: string,
    options?: MonitoringContainerAppsListLogsOptions,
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
    request.setQueryParam("include", options?.include);
    return request.send(
      this.requestCtx,
      ResourceLogsResponseSerializer.parse,
      requestOptions
    );
  }

  /** Get metrics for a container app deployment. */
  public listMetrics(
    organizationId: string,
    appId: string,
    options?: MonitoringContainerAppsListMetricsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ResourceMetricsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/monitoring/container-apps/{app_id}/metrics"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("app_id", appId, "simple", false);
    request.setQueryParam("range", options?.range);
    request.setQueryParam("from", options?.from);
    request.setQueryParam("to", options?.to);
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
  public listVolumes(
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
}
