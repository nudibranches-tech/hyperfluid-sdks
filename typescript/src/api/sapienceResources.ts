// this file is @generated

import {
  type GpuResourcesResponse,
  GpuResourcesResponseSerializer,
} from "../models/gpuResourcesResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The sapience resources operations, reached through the client's `sapienceResources`. */
export class SapienceResources {
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/sapience/gpu-resources`. */
  public listOrganizationSapienceGpuResources(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<GpuResourcesResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/sapience/gpu-resources"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      GpuResourcesResponseSerializer.parse,
      requestOptions
    );
  }
}
