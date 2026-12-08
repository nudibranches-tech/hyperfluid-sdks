// this file is @generated

import {
  type ContainerAppCrdSpecResponse,
  ContainerAppCrdSpecResponseSerializer,
} from "../models/containerAppCrdSpecResponse.js";
import {
  type CreateContainerAppCrdRequestBody,
  CreateContainerAppCrdRequestBodySerializer,
} from "../models/createContainerAppCrdRequestBody.js";
import {
  type PatchContainerAppCrdRequestBody,
  PatchContainerAppCrdRequestBodySerializer,
} from "../models/patchContainerAppCrdRequestBody.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `delete`. */
export interface ContainerAppsCrdDeleteOptions {
  /**
   * Delete the app without taking the final restore point of its volumes (ADR-0063 D9).
   * The volumes are lost with the app. Audited. Defaults to `false`.
   */
  skipFinalBackup?: boolean | undefined;
}

/**
 * The container apps crd operations, reached through the client's `containerApps.crd`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class ContainerAppsCrd {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd`. */
  public retrieve(
    organizationId: string,
    appId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ContainerAppCrdSpecResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/container-apps/{app_id}/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("app_id", appId, "simple", false);
    return request.send(
      this.requestCtx,
      ContainerAppCrdSpecResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd`. */
  public delete(
    organizationId: string,
    appId: string,
    options?: ContainerAppsCrdDeleteOptions,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/container-apps/{app_id}/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("app_id", appId, "simple", false);
    request.setQueryParam("skip_final_backup", options?.skipFinalBackup);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `PATCH /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd`. */
  public update(
    organizationId: string,
    appId: string,
    patchContainerAppCrdRequestBody: PatchContainerAppCrdRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/organizations/{organization_id}/container-apps/{app_id}/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("app_id", appId, "simple", false);
    request.setBody(
      PatchContainerAppCrdRequestBodySerializer.serialize(patchContainerAppCrdRequestBody)
    );
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `POST /api/v1/organizations/{organization_id}/container-apps/{app_id}/crd/restart`. */
  public restart(
    organizationId: string,
    appId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/container-apps/{app_id}/crd/restart"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("app_id", appId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/crd`. */
  public create(
    organizationId: string,
    harborId: string,
    createContainerAppCrdRequestBody: CreateContainerAppCrdRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/container-apps/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(
      CreateContainerAppCrdRequestBodySerializer.serialize(
        createContainerAppCrdRequestBody
      )
    );
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
