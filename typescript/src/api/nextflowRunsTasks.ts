// this file is @generated

import {
  type NextflowRunTaskResponse,
  NextflowRunTaskResponseSerializer,
} from "../models/nextflowRunTaskResponse.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";
import type { EventStream } from "../streaming.js";

/** The query and header parameters of `listLogs`. */
export interface NextflowRunsTasksListLogsOptions {
  /** Number of tail lines to start from (default: 200). */
  tailLines?: number | undefined;
}

/**
 * The nextflow runs tasks operations, reached through the client's `nextflow.runs.tasks`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class NextflowRunsTasks {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks`. */
  public list(
    organizationId: string,
    nextflowId: string,
    runId: string,
    requestOptions?: RequestOptions
  ): APIPromise<NextflowRunTaskResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("nextflow_id", nextflowId, "simple", false);
    request.setStyledPathParam("run_id", runId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          NextflowRunTaskResponseSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks/{pod_name}/logs`. */
  public listLogs(
    organizationId: string,
    nextflowId: string,
    runId: string,
    podName: string,
    options?: NextflowRunsTasksListLogsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<EventStream> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks/{pod_name}/logs"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("nextflow_id", nextflowId, "simple", false);
    request.setStyledPathParam("run_id", runId, "simple", false);
    request.setPathParam("pod_name", podName);
    request.setQueryParam("tail_lines", options?.tailLines);
    return request.sendEventStream(this.requestCtx, requestOptions);
  }
}
