// this file is @generated

import {
  type IcebergOptimizeConfig,
  IcebergOptimizeConfigSerializer,
} from "../models/icebergOptimizeConfig.js";
import {
  type IcebergOptimizeRun,
  IcebergOptimizeRunSerializer,
} from "../models/icebergOptimizeRun.js";
import {
  type IcebergOptimizeSummary,
  IcebergOptimizeSummarySerializer,
} from "../models/icebergOptimizeSummary.js";
import type { LogLevel } from "../models/logLevel.js";
import type { LogStream } from "../models/logStream.js";
import type { MetricsRange } from "../models/metricsRange.js";
import {
  type OptimizeStatusAck,
  OptimizeStatusAckSerializer,
} from "../models/optimizeStatusAck.js";
import {
  type RegisterOptimizeRunRequest,
  RegisterOptimizeRunRequestSerializer,
} from "../models/registerOptimizeRunRequest.js";
import {
  type RegisterOptimizeRunResponse,
  RegisterOptimizeRunResponseSerializer,
} from "../models/registerOptimizeRunResponse.js";
import {
  type ResourceLogsResponse,
  ResourceLogsResponseSerializer,
} from "../models/resourceLogsResponse.js";
import type { SearchMode } from "../models/searchMode.js";
import {
  type UpdateOptimizeRunStatusRequest,
  UpdateOptimizeRunStatusRequestSerializer,
} from "../models/updateOptimizeRunStatusRequest.js";
import {
  type UpsertOptimizeConfigRequest,
  UpsertOptimizeConfigRequestSerializer,
} from "../models/upsertOptimizeConfigRequest.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `listDataContainerOptimizeHistory`. */
export interface IcebergOptimizeListDataContainerOptimizeHistoryOptions {
  limit?: number | undefined;
  offset?: number | undefined;
}

/** The query and header parameters of `listDataContainerOptimizeRunLogs`. */
export interface IcebergOptimizeListDataContainerOptimizeRunLogsOptions {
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

/** The iceberg optimize operations, reached through the client's `icebergOptimize`. */
export class IcebergOptimize {
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * The runner announcing itself before it touches a table.
   *
   * This is what makes a SCHEDULED run visible: nothing else creates a row for
   * it. It also hands the runner back the snapshot each table was left at by the
   * last successful run, which is what `skip_unchanged` compares against.
   */
  public createRun(
    optimizeName: string,
    registerOptimizeRunRequest: RegisterOptimizeRunRequest,
    requestOptions?: RequestOptions
  ): APIPromise<RegisterOptimizeRunResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/internal/iceberg-optimize/{optimize_name}/runs"
    );

    request.setPathParam("optimize_name", optimizeName);
    request.setBody(
      RegisterOptimizeRunRequestSerializer.serialize(registerOptimizeRunRequest)
    );
    return request.send(
      this.requestCtx,
      RegisterOptimizeRunResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * A runner report for ONE run.
   *
   * Writes are ignored once the row is terminal, so a pod that comes back after
   * the reaper settled its run cannot rewrite the outcome. That case answers 200
   * with `updated: false` rather than an error: the runner has nothing to retry.
   */
  public updateRunStatus(
    optimizeName: string,
    runId: string,
    updateOptimizeRunStatusRequest: UpdateOptimizeRunStatusRequest,
    requestOptions?: RequestOptions
  ): APIPromise<OptimizeStatusAck> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/internal/iceberg-optimize/{optimize_name}/runs/{run_id}/status"
    );

    request.setPathParam("optimize_name", optimizeName);
    request.setStyledPathParam("run_id", runId, "simple", false);
    request.setBody(
      UpdateOptimizeRunStatusRequestSerializer.serialize(updateOptimizeRunStatusRequest)
    );
    return request.send(
      this.requestCtx,
      OptimizeStatusAckSerializer.parse,
      requestOptions
    );
  }

  /**
   * DEPRECATED — the run-less callback a pre-registration runner sends.
   *
   * Kept only so a Job already in flight across an upgrade can still report
   * instead of being reaped. It resolves to the newest run of this config that
   * is still `running`, and does nothing when there is none — which is the
   * honest answer: without a run id there is no row such a report belongs to.
   * Delete once no cluster runs an optimizer image older than the registration
   * endpoint.
   */
  public updateStatus(
    optimizeName: string,
    updateOptimizeRunStatusRequest: UpdateOptimizeRunStatusRequest,
    requestOptions?: RequestOptions
  ): APIPromise<OptimizeStatusAck> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/internal/iceberg-optimize/{optimize_name}/status"
    );

    request.setPathParam("optimize_name", optimizeName);
    request.setBody(
      UpdateOptimizeRunStatusRequestSerializer.serialize(updateOptimizeRunStatusRequest)
    );
    return request.send(
      this.requestCtx,
      OptimizeStatusAckSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/data-containers/{data_container_id}/optimize`. */
  public retrieveDataContainerOptimize(
    dataContainerId: string,
    requestOptions?: RequestOptions
  ): APIPromise<IcebergOptimizeConfig> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/data-containers/{data_container_id}/optimize"
    );

    request.setStyledPathParam("data_container_id", dataContainerId, "simple", false);
    return request.send(
      this.requestCtx,
      IcebergOptimizeConfigSerializer.parse,
      requestOptions
    );
  }

  /** `PUT /api/v1/data-containers/{data_container_id}/optimize`. */
  public updateDataContainerOptimize(
    dataContainerId: string,
    upsertOptimizeConfigRequest: UpsertOptimizeConfigRequest,
    requestOptions?: RequestOptions
  ): APIPromise<IcebergOptimizeConfig> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/data-containers/{data_container_id}/optimize"
    );

    request.setStyledPathParam("data_container_id", dataContainerId, "simple", false);
    request.setBody(
      UpsertOptimizeConfigRequestSerializer.serialize(upsertOptimizeConfigRequest)
    );
    return request.send(
      this.requestCtx,
      IcebergOptimizeConfigSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/data-containers/{data_container_id}/optimize`. */
  public deleteDataContainerOptimize(
    dataContainerId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/data-containers/{data_container_id}/optimize"
    );

    request.setStyledPathParam("data_container_id", dataContainerId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `GET /api/v1/data-containers/{data_container_id}/optimize/history`. */
  public listDataContainerOptimizeHistory(
    dataContainerId: string,
    options?: IcebergOptimizeListDataContainerOptimizeHistoryOptions,
    requestOptions?: RequestOptions
  ): APIPromise<IcebergOptimizeRun[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/data-containers/{data_container_id}/optimize/history"
    );

    request.setStyledPathParam("data_container_id", dataContainerId, "simple", false);
    request.setQueryParam("limit", options?.limit);
    request.setQueryParam("offset", options?.offset);
    return request.send(
      this.requestCtx,
      (json: any[]) => json.map((item) => IcebergOptimizeRunSerializer.parse(item)),
      requestOptions
    );
  }

  /** `GET /api/v1/data-containers/{data_container_id}/optimize/runs/{run_id}`. */
  public retrieveDataContainerOptimizeRun(
    dataContainerId: string,
    runId: string,
    requestOptions?: RequestOptions
  ): APIPromise<IcebergOptimizeRun> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/data-containers/{data_container_id}/optimize/runs/{run_id}"
    );

    request.setStyledPathParam("data_container_id", dataContainerId, "simple", false);
    request.setStyledPathParam("run_id", runId, "simple", false);
    return request.send(
      this.requestCtx,
      IcebergOptimizeRunSerializer.parse,
      requestOptions
    );
  }

  /**
   * The logs of one maintenance run, read from the collected pod stream
   * (ADR-0020), newest first.
   *
   * A run is exactly one pod, whose name it recorded when it registered, so this
   * route resolves `run → pod` and hands off to `MonitoringService::resource_logs`
   * like every other `/logs` route. The `pod` query parameter is accepted (the
   * shared logs parameter set) but ignored — the run already pins one pod.
   *
   * The query window defaults to the run's own span, so no `range` or
   * `start`/`end` is needed to read an old run; supplying both overrides it.
   */
  public listDataContainerOptimizeRunLogs(
    dataContainerId: string,
    runId: string,
    options?: IcebergOptimizeListDataContainerOptimizeRunLogsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ResourceLogsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/data-containers/{data_container_id}/optimize/runs/{run_id}/logs"
    );

    request.setStyledPathParam("data_container_id", dataContainerId, "simple", false);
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
    return request.send(
      this.requestCtx,
      ResourceLogsResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Rolling outcome of this catalog's maintenance.
   *
   * Read from the runs the console recorded, not from the metrics store: the
   * runner is a batch pod that is gone by the time anyone looks, so what it did
   * is reported to us and kept rather than scraped.
   */
  public retrieveDataContainerOptimizeSummary(
    dataContainerId: string,
    requestOptions?: RequestOptions
  ): APIPromise<IcebergOptimizeSummary> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/data-containers/{data_container_id}/optimize/summary"
    );

    request.setStyledPathParam("data_container_id", dataContainerId, "simple", false);
    return request.send(
      this.requestCtx,
      IcebergOptimizeSummarySerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/data-containers/{data_container_id}/optimize/trigger`. */
  public optimizeTriggerDataContainer(
    dataContainerId: string,
    requestOptions?: RequestOptions
  ): APIPromise<IcebergOptimizeRun> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/data-containers/{data_container_id}/optimize/trigger"
    );

    request.setStyledPathParam("data_container_id", dataContainerId, "simple", false);
    return request.send(
      this.requestCtx,
      IcebergOptimizeRunSerializer.parse,
      requestOptions
    );
  }
}
