// this file is @generated

import {
  type LaunchNextflowRunRequestBody,
  LaunchNextflowRunRequestBodySerializer,
} from "../models/launchNextflowRunRequestBody.js";
import {
  type NextflowRunDetailResponse,
  NextflowRunDetailResponseSerializer,
} from "../models/nextflowRunDetailResponse.js";
import {
  type NextflowRunResponse,
  NextflowRunResponseSerializer,
} from "../models/nextflowRunResponse.js";
import { decodeList, decodePath } from "../decode.js";
import { NextflowRunsTasks } from "./nextflowRunsTasks.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";
import type { EventStream } from "../streaming.js";

/** The query and header parameters of `listLogs`. */
export interface NextflowRunsListLogsOptions {
  /** Number of tail lines to start from (default: 200). */
  tailLines?: number | undefined;
}

/**
 * The nextflow runs operations, reached through the client's `nextflow.runs`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class NextflowRuns {
  private _tasks?: NextflowRunsTasks;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The tasks operations. */
  public get tasks(): NextflowRunsTasks {
    this._tasks ??= new NextflowRunsTasks(this.requestCtx);
    return this._tasks;
  }

  /** `GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs`. */
  public list(
    organizationId: string,
    nextflowId: string,
    requestOptions?: RequestOptions
  ): APIPromise<NextflowRunResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("nextflow_id", nextflowId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          NextflowRunResponseSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs`. */
  public create(
    organizationId: string,
    nextflowId: string,
    launchNextflowRunRequestBody: LaunchNextflowRunRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<NextflowRunResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("nextflow_id", nextflowId, "simple", false);
    request.setBody(
      LaunchNextflowRunRequestBodySerializer.serialize(launchNextflowRunRequestBody)
    );
    return request.send(
      this.requestCtx,
      NextflowRunResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}`. */
  public retrieve(
    organizationId: string,
    nextflowId: string,
    runId: string,
    requestOptions?: RequestOptions
  ): APIPromise<NextflowRunDetailResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("nextflow_id", nextflowId, "simple", false);
    request.setStyledPathParam("run_id", runId, "simple", false);
    return request.send(
      this.requestCtx,
      NextflowRunDetailResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}`. */
  public delete(
    organizationId: string,
    nextflowId: string,
    runId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("nextflow_id", nextflowId, "simple", false);
    request.setStyledPathParam("run_id", runId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `POST /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/cancel`. */
  public cancel(
    organizationId: string,
    nextflowId: string,
    runId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/cancel"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("nextflow_id", nextflowId, "simple", false);
    request.setStyledPathParam("run_id", runId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/logs`. */
  public listLogs(
    organizationId: string,
    nextflowId: string,
    runId: string,
    options?: NextflowRunsListLogsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<EventStream> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/logs"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("nextflow_id", nextflowId, "simple", false);
    request.setStyledPathParam("run_id", runId, "simple", false);
    request.setQueryParam("tail_lines", options?.tailLines);
    return request.sendEventStream(this.requestCtx, requestOptions);
  }
}
