// this file is @generated

import {
  type CreateDagsterCrdRequestBody,
  CreateDagsterCrdRequestBodySerializer,
} from "../models/createDagsterCrdRequestBody.js";
import {
  type DagsterCrdSpecResponse,
  DagsterCrdSpecResponseSerializer,
} from "../models/dagsterCrdSpecResponse.js";
import {
  type DagsterResponse,
  DagsterResponseSerializer,
} from "../models/dagsterResponse.js";
import {
  type PatchDagsterCrdRequestBody,
  PatchDagsterCrdRequestBodySerializer,
} from "../models/patchDagsterCrdRequestBody.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The dagsters operations, reached through the client's `dagsters`. */
export class Dagsters {
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/dagsters/{instance_id}`. */
  public retrieve(
    organizationId: string,
    instanceId: string,
    requestOptions?: RequestOptions
  ): APIPromise<DagsterResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/dagsters/{instance_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    return request.send(this.requestCtx, DagsterResponseSerializer.parse, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/dagsters/{instance_id}/crd`. */
  public retrieveCrd(
    organizationId: string,
    instanceId: string,
    requestOptions?: RequestOptions
  ): APIPromise<DagsterCrdSpecResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/dagsters/{instance_id}/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    return request.send(
      this.requestCtx,
      DagsterCrdSpecResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/dagsters/{instance_id}/crd`. */
  public deleteCrd(
    organizationId: string,
    instanceId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/dagsters/{instance_id}/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `PATCH /api/v1/organizations/{organization_id}/dagsters/{instance_id}/crd`. */
  public updateCrd(
    organizationId: string,
    instanceId: string,
    patchDagsterCrdRequestBody: PatchDagsterCrdRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/organizations/{organization_id}/dagsters/{instance_id}/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    request.setBody(
      PatchDagsterCrdRequestBodySerializer.serialize(patchDagsterCrdRequestBody)
    );
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/dagsters`. */
  public list(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<DagsterResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/dagsters"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any[]) => json.map((item) => DagsterResponseSerializer.parse(item)),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/dagsters/crd`. */
  public createCrd(
    organizationId: string,
    harborId: string,
    createDagsterCrdRequestBody: CreateDagsterCrdRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<DagsterResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/dagsters/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(
      CreateDagsterCrdRequestBodySerializer.serialize(createDagsterCrdRequestBody)
    );
    return request.send(this.requestCtx, DagsterResponseSerializer.parse, requestOptions);
  }
}
