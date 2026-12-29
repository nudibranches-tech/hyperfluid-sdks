// this file is @generated

import {
  type AirflowCrdSpecResponse,
  AirflowCrdSpecResponseSerializer,
} from "../models/airflowCrdSpecResponse.js";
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
import {
  type RefreshAirflowDagsResponse,
  RefreshAirflowDagsResponseSerializer,
} from "../models/refreshAirflowDagsResponse.js";
import { decodeList, decodePath } from "../decode.js";
import { AirflowsPods } from "./airflowsPods.js";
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

/** The query and header parameters of `list`. */
export interface AirflowsListOptions {
  /**
   * Keep only the resource with this exact slug (case-sensitive). Absent:
   * no slug filter.
   */
  slug?: string | undefined;
}

/**
 * The airflows operations, reached through the client's `airflows`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class Airflows {
  private _pods?: AirflowsPods;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The pods operations. */
  public get pods(): AirflowsPods {
    this._pods ??= new AirflowsPods(this.requestCtx);
    return this._pods;
  }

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

  /** `POST /api/v1/organizations/{organization_id}/airflows/{instance_id}/dags/refresh`. */
  public refreshDags(
    organizationId: string,
    instanceId: string,
    requestOptions?: RequestOptions
  ): APIPromise<RefreshAirflowDagsResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/airflows/{instance_id}/dags/refresh"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    return request.send(
      this.requestCtx,
      RefreshAirflowDagsResponseSerializer.parse,
      requestOptions
    );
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
    options?: AirflowsListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<AirflowResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/airflows"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setQueryParam("slug", options?.slug);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          AirflowResponseSerializer.parse(item, decodePath(p, i))
        ),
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
