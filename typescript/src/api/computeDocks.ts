// this file is @generated

import {
  type ComputeDockCrdSpecResponse,
  ComputeDockCrdSpecResponseSerializer,
} from "../models/computeDockCrdSpecResponse.js";
import {
  type ComputeDockResponse,
  ComputeDockResponseSerializer,
} from "../models/computeDockResponse.js";
import {
  type CreateComputeDockCrdRequestBody,
  CreateComputeDockCrdRequestBodySerializer,
} from "../models/createComputeDockCrdRequestBody.js";
import {
  type PatchComputeDockCrdRequestBody,
  PatchComputeDockCrdRequestBodySerializer,
} from "../models/patchComputeDockCrdRequestBody.js";
import {
  type PatchComputeDockCrdResponse,
  PatchComputeDockCrdResponseSerializer,
} from "../models/patchComputeDockCrdResponse.js";
import {
  type SignComputeDockSshKeyRequest,
  SignComputeDockSshKeyRequestSerializer,
} from "../models/signComputeDockSshKeyRequest.js";
import {
  type SignComputeDockSshKeyResponse,
  SignComputeDockSshKeyResponseSerializer,
} from "../models/signComputeDockSshKeyResponse.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `list`. */
export interface ComputeDocksListOptions {
  /**
   * Keep only the resource with this exact slug (case-sensitive). Absent:
   * no slug filter.
   */
  slug?: string | undefined;
}

/**
 * The compute docks operations, reached through the client's `computeDocks`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class ComputeDocks {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `POST /api/v1/organizations/{organization_id}/compute-docks/{compute_dock_id}/ssh/sign`. */
  public sshSign(
    organizationId: string,
    computeDockId: string,
    signComputeDockSshKeyRequest: SignComputeDockSshKeyRequest,
    requestOptions?: RequestOptions
  ): APIPromise<SignComputeDockSshKeyResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/compute-docks/{compute_dock_id}/ssh/sign"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("compute_dock_id", computeDockId, "simple", false);
    request.setBody(
      SignComputeDockSshKeyRequestSerializer.serialize(signComputeDockSshKeyRequest)
    );
    return request.send(
      this.requestCtx,
      SignComputeDockSshKeyResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/compute-docks/{instance_id}`. */
  public retrieve(
    organizationId: string,
    instanceId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ComputeDockResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/compute-docks/{instance_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    return request.send(
      this.requestCtx,
      ComputeDockResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd`. */
  public retrieveCrd(
    organizationId: string,
    instanceId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ComputeDockCrdSpecResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    return request.send(
      this.requestCtx,
      ComputeDockCrdSpecResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd`. */
  public deleteCrd(
    organizationId: string,
    instanceId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `PATCH /api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd`. */
  public updateCrd(
    organizationId: string,
    instanceId: string,
    patchComputeDockCrdRequestBody: PatchComputeDockCrdRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<PatchComputeDockCrdResponse> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/organizations/{organization_id}/compute-docks/{instance_id}/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    request.setBody(
      PatchComputeDockCrdRequestBodySerializer.serialize(patchComputeDockCrdRequestBody)
    );
    return request.send(
      this.requestCtx,
      PatchComputeDockCrdResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/compute-docks`. */
  public list(
    organizationId: string,
    harborId: string,
    options?: ComputeDocksListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ComputeDockResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/compute-docks"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setQueryParam("slug", options?.slug);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          ComputeDockResponseSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/compute-docks/crd`. */
  public createCrd(
    organizationId: string,
    harborId: string,
    createComputeDockCrdRequestBody: CreateComputeDockCrdRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<ComputeDockResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/compute-docks/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(
      CreateComputeDockCrdRequestBodySerializer.serialize(createComputeDockCrdRequestBody)
    );
    return request.send(
      this.requestCtx,
      ComputeDockResponseSerializer.parse,
      requestOptions
    );
  }
}
