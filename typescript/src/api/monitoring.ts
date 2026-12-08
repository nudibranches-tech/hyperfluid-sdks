// this file is @generated

import type { LogLevel } from "../models/logLevel.js";
import type { LogStream } from "../models/logStream.js";
import type { LogsInclude } from "../models/logsInclude.js";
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
import { MonitoringBifrost } from "./monitoringBifrost.js";
import { MonitoringComputeDocks } from "./monitoringComputeDocks.js";
import { MonitoringContainerApps } from "./monitoringContainerApps.js";
import { MonitoringDataDocks } from "./monitoringDataDocks.js";
import { MonitoringDevWorkstations } from "./monitoringDevWorkstations.js";
import { MonitoringHarbors } from "./monitoringHarbors.js";
import { MonitoringHfKeyValueCaches } from "./monitoringHfKeyValueCaches.js";
import { MonitoringHfRabbitmqs } from "./monitoringHfRabbitmqs.js";
import { MonitoringKafkaServices } from "./monitoringKafkaServices.js";
import { MonitoringManagedPostgresqls } from "./monitoringManagedPostgresqls.js";
import { MonitoringModelServings } from "./monitoringModelServings.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `listAiAgentMetrics`. */
export interface MonitoringListAiAgentMetricsOptions {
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
  /**
   * Only the pods of this role: `head` (the `nextflow run` console output),
   * `task` or `cleanup`. Omitted: every pod of the run.
   */
  role?: NextflowPodRole | undefined;
}

/** The query and header parameters of `retrieveOverview`. */
export interface MonitoringRetrieveOverviewOptions {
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

/** The query and header parameters of `listScheduledQueryMetrics`. */
export interface MonitoringListScheduledQueryMetricsOptions {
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
 * The monitoring operations, reached through the client's `monitoring`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class Monitoring {
  private _bifrost?: MonitoringBifrost;
  private _computeDocks?: MonitoringComputeDocks;
  private _containerApps?: MonitoringContainerApps;
  private _dataDocks?: MonitoringDataDocks;
  private _devWorkstations?: MonitoringDevWorkstations;
  private _harbors?: MonitoringHarbors;
  private _hfKeyValueCaches?: MonitoringHfKeyValueCaches;
  private _hfRabbitmqs?: MonitoringHfRabbitmqs;
  private _kafkaServices?: MonitoringKafkaServices;
  private _managedPostgresqls?: MonitoringManagedPostgresqls;
  private _modelServings?: MonitoringModelServings;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The bifrost operations. */
  public get bifrost(): MonitoringBifrost {
    this._bifrost ??= new MonitoringBifrost(this.requestCtx);
    return this._bifrost;
  }

  /** The compute docks operations. */
  public get computeDocks(): MonitoringComputeDocks {
    this._computeDocks ??= new MonitoringComputeDocks(this.requestCtx);
    return this._computeDocks;
  }

  /** The container apps operations. */
  public get containerApps(): MonitoringContainerApps {
    this._containerApps ??= new MonitoringContainerApps(this.requestCtx);
    return this._containerApps;
  }

  /** The data docks operations. */
  public get dataDocks(): MonitoringDataDocks {
    this._dataDocks ??= new MonitoringDataDocks(this.requestCtx);
    return this._dataDocks;
  }

  /** The dev workstations operations. */
  public get devWorkstations(): MonitoringDevWorkstations {
    this._devWorkstations ??= new MonitoringDevWorkstations(this.requestCtx);
    return this._devWorkstations;
  }

  /** The harbors operations. */
  public get harbors(): MonitoringHarbors {
    this._harbors ??= new MonitoringHarbors(this.requestCtx);
    return this._harbors;
  }

  /** The hf key value caches operations. */
  public get hfKeyValueCaches(): MonitoringHfKeyValueCaches {
    this._hfKeyValueCaches ??= new MonitoringHfKeyValueCaches(this.requestCtx);
    return this._hfKeyValueCaches;
  }

  /** The hf rabbitmqs operations. */
  public get hfRabbitmqs(): MonitoringHfRabbitmqs {
    this._hfRabbitmqs ??= new MonitoringHfRabbitmqs(this.requestCtx);
    return this._hfRabbitmqs;
  }

  /** The kafka services operations. */
  public get kafkaServices(): MonitoringKafkaServices {
    this._kafkaServices ??= new MonitoringKafkaServices(this.requestCtx);
    return this._kafkaServices;
  }

  /** The managed postgresqls operations. */
  public get managedPostgresqls(): MonitoringManagedPostgresqls {
    this._managedPostgresqls ??= new MonitoringManagedPostgresqls(this.requestCtx);
    return this._managedPostgresqls;
  }

  /** The model servings operations. */
  public get modelServings(): MonitoringModelServings {
    this._modelServings ??= new MonitoringModelServings(this.requestCtx);
    return this._modelServings;
  }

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
    request.setQueryParam("from", options?.from);
    request.setQueryParam("to", options?.to);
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
    request.setQueryParam("include", options?.include);
    return request.send(
      this.requestCtx,
      ResourceLogsResponseSerializer.parse,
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
    request.setQueryParam("include", options?.include);
    return request.send(
      this.requestCtx,
      ResourceLogsResponseSerializer.parse,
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
    request.setQueryParam("include", options?.include);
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
    request.setQueryParam("from", options?.from);
    request.setQueryParam("to", options?.to);
    return request.send(
      this.requestCtx,
      ResourceMetricsResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Get metrics for a scheduled query.
   *
   * One panel, the query's consecutive failed scheduled runs. A query without
   * a live schedule answers 200 with an empty series: nothing pushes a streak
   * for it.
   */
  public listScheduledQueryMetrics(
    organizationId: string,
    queryId: string,
    options?: MonitoringListScheduledQueryMetricsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ResourceMetricsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/monitoring/scheduled-queries/{query_id}/metrics"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("query_id", queryId, "simple", false);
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
