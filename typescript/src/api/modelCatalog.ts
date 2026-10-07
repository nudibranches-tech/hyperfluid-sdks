// this file is @generated

import {
  type ModelCatalogResponse,
  ModelCatalogResponseSerializer,
} from "../models/modelCatalogResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `retrieve`. */
export interface ModelCatalogRetrieveOptions {
  search?: string | undefined;
  vendor?: string | undefined;
  limit?: number | undefined;
  offset?: number | undefined;
}

/** The model catalog operations, reached through the client's `modelCatalog`. */
export class ModelCatalog {
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The models this organization may add, cheapest first. */
  public retrieve(
    organizationId: string,
    options?: ModelCatalogRetrieveOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ModelCatalogResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/sapience/model-catalog"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("search", options?.search);
    request.setQueryParam("vendor", options?.vendor);
    request.setQueryParam("limit", options?.limit);
    request.setQueryParam("offset", options?.offset);
    return request.send(
      this.requestCtx,
      ModelCatalogResponseSerializer.parse,
      requestOptions
    );
  }
}
