// this file is @generated

import {
  type VersionsResponse,
  VersionsResponseSerializer,
} from "../models/versionsResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The terraform registry operations, reached through the client's `terraformRegistry`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class TerraformRegistry {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /v1/providers/{namespace}/{provider_type}/versions`. */
  public listProviderVersions(
    namespace: string,
    providerType: string,
    requestOptions?: RequestOptions
  ): APIPromise<VersionsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/v1/providers/{namespace}/{provider_type}/versions"
    );

    request.setPathParam("namespace", namespace);
    request.setPathParam("provider_type", providerType);
    request.setSecurity([]);
    return request.send(
      this.requestCtx,
      VersionsResponseSerializer.parse,
      requestOptions
    );
  }
}
