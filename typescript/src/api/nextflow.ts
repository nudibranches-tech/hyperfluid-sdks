// this file is @generated

import {
  type CreateNextflowCrdRequestBody,
  CreateNextflowCrdRequestBodySerializer,
} from "../models/createNextflowCrdRequestBody.js";
import {
  type LaunchNextflowRunRequestBody,
  LaunchNextflowRunRequestBodySerializer,
} from "../models/launchNextflowRunRequestBody.js";
import {
  type NextflowCrdResponse,
  NextflowCrdResponseSerializer,
} from "../models/nextflowCrdResponse.js";
import {
  type NextflowDefaultsResponse,
  NextflowDefaultsResponseSerializer,
} from "../models/nextflowDefaultsResponse.js";
import {
  type NextflowResponse,
  NextflowResponseSerializer,
} from "../models/nextflowResponse.js";
import {
  type NextflowRunDetailResponse,
  NextflowRunDetailResponseSerializer,
} from "../models/nextflowRunDetailResponse.js";
import {
  type NextflowRunResponse,
  NextflowRunResponseSerializer,
} from "../models/nextflowRunResponse.js";
import {
  type NextflowRunTaskResponse,
  NextflowRunTaskResponseSerializer,
} from "../models/nextflowRunTaskResponse.js";
import {
  type PatchNextflowCrdRequestBody,
  PatchNextflowCrdRequestBodySerializer,
} from "../models/patchNextflowCrdRequestBody.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";
import type { EventStream } from "../streaming.js";

/** The query and header parameters of `listRunLogs`. */
export interface NextflowListRunLogsOptions {
  /** Number of tail lines to start from (default: 200). */
  tailLines?: number | undefined;
}

/** The query and header parameters of `listRunTaskLogs`. */
export interface NextflowListRunTaskLogsOptions {
  /** Number of tail lines to start from (default: 200). */
  tailLines?: number | undefined;
}

/** The nextflow operations, reached through the client's `nextflow`. */
export class Nextflow {
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows`. */
  public list(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<NextflowResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any[]) => json.map((item) => NextflowResponseSerializer.parse(item)),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/crd`. */
  public createCrd(
    organizationId: string,
    harborId: string,
    createNextflowCrdRequestBody: CreateNextflowCrdRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<NextflowResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(
      CreateNextflowCrdRequestBodySerializer.serialize(createNextflowCrdRequestBody)
    );
    return request.send(
      this.requestCtx,
      NextflowResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/defaults`. */
  public listDefaults(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<NextflowDefaultsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/defaults"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      NextflowDefaultsResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}`. */
  public retrieve(
    organizationId: string,
    nextflowId: string,
    requestOptions?: RequestOptions
  ): APIPromise<NextflowResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("nextflow_id", nextflowId, "simple", false);
    return request.send(
      this.requestCtx,
      NextflowResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd`. */
  public retrieveCrd(
    organizationId: string,
    nextflowId: string,
    requestOptions?: RequestOptions
  ): APIPromise<NextflowCrdResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("nextflow_id", nextflowId, "simple", false);
    return request.send(
      this.requestCtx,
      NextflowCrdResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd`. */
  public deleteCrd(
    organizationId: string,
    nextflowId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("nextflow_id", nextflowId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `PATCH /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd`. */
  public updateCrd(
    organizationId: string,
    nextflowId: string,
    patchNextflowCrdRequestBody: PatchNextflowCrdRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("nextflow_id", nextflowId, "simple", false);
    request.setBody(
      PatchNextflowCrdRequestBodySerializer.serialize(patchNextflowCrdRequestBody)
    );
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs`. */
  public listRuns(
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
      (json: any[]) => json.map((item) => NextflowRunResponseSerializer.parse(item)),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs`. */
  public createRun(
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
  public retrieveRun(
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
  public deleteRun(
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
  public cancelRun(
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
  public listRunLogs(
    organizationId: string,
    nextflowId: string,
    runId: string,
    options?: NextflowListRunLogsOptions,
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

  /** `GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks`. */
  public listRunTasks(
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
      (json: any[]) => json.map((item) => NextflowRunTaskResponseSerializer.parse(item)),
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks/{pod_name}/logs`. */
  public listRunTaskLogs(
    organizationId: string,
    nextflowId: string,
    runId: string,
    podName: string,
    options?: NextflowListRunTaskLogsOptions,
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
