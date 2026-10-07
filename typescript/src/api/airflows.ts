// this file is @generated

import {
  type AirflowCrdSpecResponse,
  AirflowCrdSpecResponseSerializer,
} from "../models/airflowCrdSpecResponse.js";
import {
  type AirflowPodResponse,
  AirflowPodResponseSerializer,
} from "../models/airflowPodResponse.js";
import {
  type AirflowResponse,
  AirflowResponseSerializer,
} from "../models/airflowResponse.js";
import {
  type CreateAirflowCrdRequestBody,
  CreateAirflowCrdRequestBodySerializer,
} from "../models/createAirflowCrdRequestBody.js";
import {
  type PatchAirflowCrdRequestBody,
  PatchAirflowCrdRequestBodySerializer,
} from "../models/patchAirflowCrdRequestBody.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";
import type { EventStream } from "../streaming.js";

/** The query and header parameters of `listLogs`. */
export interface AirflowsListLogsOptions {
  /** Number of tail lines per container to start from (default: 50) */
  tailLines?: number | undefined;
}

/** The query and header parameters of `listPodLogs`. */
export interface AirflowsListPodLogsOptions {
  /** Number of tail lines to start from (default: 100) */
  tailLines?: number | undefined;
  /** Read logs from the previous (last terminated) container instance so crash-loop output survives a restart (default: false) */
  previous?: boolean | undefined;
  /** Container to read. Defaults to the component's own container (`airflow-scheduler` and friends, `base` on a task pod); name one explicitly to read a component pod's `dag-sync` sidecar or an init container. */
  container?: string | undefined;
}

/** The airflows operations, reached through the client's `airflows`. */
export class Airflows {
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/airflows/{instance_id}`. */
  public retrieve(
    organizationId: string,
    instanceId: string,
    requestOptions?: RequestOptions
  ): APIPromise<AirflowResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/airflows/{instance_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    return request.send(this.requestCtx, AirflowResponseSerializer.parse, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/crd`. */
  public retrieveCrd(
    organizationId: string,
    instanceId: string,
    requestOptions?: RequestOptions
  ): APIPromise<AirflowCrdSpecResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/airflows/{instance_id}/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    return request.send(
      this.requestCtx,
      AirflowCrdSpecResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/airflows/{instance_id}/crd`. */
  public deleteCrd(
    organizationId: string,
    instanceId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/airflows/{instance_id}/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `PATCH /api/v1/organizations/{organization_id}/airflows/{instance_id}/crd`. */
  public updateCrd(
    organizationId: string,
    instanceId: string,
    patchAirflowCrdRequestBody: PatchAirflowCrdRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/organizations/{organization_id}/airflows/{instance_id}/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    request.setBody(
      PatchAirflowCrdRequestBodySerializer.serialize(patchAirflowCrdRequestBody)
    );
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/logs`. */
  public listLogs(
    organizationId: string,
    instanceId: string,
    options?: AirflowsListLogsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<EventStream> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/airflows/{instance_id}/logs"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    request.setQueryParam("tail_lines", options?.tailLines);
    return request.sendEventStream(this.requestCtx, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/pods`. */
  public listPods(
    organizationId: string,
    instanceId: string,
    requestOptions?: RequestOptions
  ): APIPromise<AirflowPodResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/airflows/{instance_id}/pods"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any[]) => json.map((item) => AirflowPodResponseSerializer.parse(item)),
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/pods/{pod_name}/logs`. */
  public listPodLogs(
    organizationId: string,
    instanceId: string,
    podName: string,
    options?: AirflowsListPodLogsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<EventStream> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/airflows/{instance_id}/pods/{pod_name}/logs"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    request.setPathParam("pod_name", podName);
    request.setQueryParam("tail_lines", options?.tailLines);
    request.setQueryParam("previous", options?.previous);
    request.setQueryParam("container", options?.container);
    return request.sendEventStream(this.requestCtx, requestOptions);
  }

  /** `POST /api/v1/organizations/{organization_id}/airflows/{instance_id}/restart`. */
  public restart(
    organizationId: string,
    instanceId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/airflows/{instance_id}/restart"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/airflows`. */
  public list(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<AirflowResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/airflows"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any[]) => json.map((item) => AirflowResponseSerializer.parse(item)),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/airflows/crd`. */
  public createCrd(
    organizationId: string,
    harborId: string,
    createAirflowCrdRequestBody: CreateAirflowCrdRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<AirflowResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/airflows/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(
      CreateAirflowCrdRequestBodySerializer.serialize(createAirflowCrdRequestBody)
    );
    return request.send(this.requestCtx, AirflowResponseSerializer.parse, requestOptions);
  }
}
