// this file is @generated

import {
  type CreateModelServingRequest,
  CreateModelServingRequestSerializer,
} from "../models/createModelServingRequest.js";
import {
  type GpuAvailabilityResponse,
  GpuAvailabilityResponseSerializer,
} from "../models/gpuAvailabilityResponse.js";
import {
  type ModelServingResponse,
  ModelServingResponseSerializer,
} from "../models/modelServingResponse.js";
import {
  type PatchModelServingRequest,
  PatchModelServingRequestSerializer,
} from "../models/patchModelServingRequest.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The model serving operations, reached through the client's `modelServing`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class ModelServing {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/model-servings`. */
  public list(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ModelServingResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/model-servings"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          ModelServingResponseSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/model-servings`. */
  public create(
    organizationId: string,
    createModelServingRequest: CreateModelServingRequest,
    requestOptions?: RequestOptions
  ): APIPromise<ModelServingResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/model-servings"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(
      CreateModelServingRequestSerializer.serialize(createModelServingRequest)
    );
    return request.send(
      this.requestCtx,
      ModelServingResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * The three admission inputs, read once, for the console's deploy surface.
   *
   * Deliberately open with the entitlement OFF and the budget at 0 — an org
   * that may not deploy still gets a 200 here describing exactly that, so the
   * surface can explain itself instead of rendering a dead form. Nothing here
   * leaks another tenant's data: it is this org's own grant plus the fleet
   * aggregates the Resources tab already shows.
   */
  public retrieveGpuAvailability(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<GpuAvailabilityResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/model-servings/gpu-availability"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      GpuAvailabilityResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/model-servings/{name}`. */
  public retrieve(
    organizationId: string,
    name: string,
    requestOptions?: RequestOptions
  ): APIPromise<ModelServingResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/model-servings/{name}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setPathParam("name", name);
    return request.send(
      this.requestCtx,
      ModelServingResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/model-servings/{name}`. */
  public delete(
    organizationId: string,
    name: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/model-servings/{name}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setPathParam("name", name);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `PATCH /api/v1/organizations/{organization_id}/model-servings/{name}`. */
  public update(
    organizationId: string,
    name: string,
    patchModelServingRequest: PatchModelServingRequest,
    requestOptions?: RequestOptions
  ): APIPromise<ModelServingResponse> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/organizations/{organization_id}/model-servings/{name}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setPathParam("name", name);
    request.setBody(
      PatchModelServingRequestSerializer.serialize(patchModelServingRequest)
    );
    return request.send(
      this.requestCtx,
      ModelServingResponseSerializer.parse,
      requestOptions
    );
  }
}
