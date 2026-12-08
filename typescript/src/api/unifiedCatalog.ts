// this file is @generated

import {
  type UnifiedCatalogResponse,
  UnifiedCatalogResponseSerializer,
} from "../models/unifiedCatalogResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `retrieve`. */
export interface UnifiedCatalogRetrieveOptions {
  /** Optional harbor ID to filter data docks by environment */
  harborId?: string | undefined;
}

/**
 * The unified catalog operations, reached through the client's `unifiedCatalog`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class UnifiedCatalog {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** Get unified catalog of all tables from Trino DataDocks */
  public retrieve(
    options?: UnifiedCatalogRetrieveOptions,
    requestOptions?: RequestOptions
  ): APIPromise<UnifiedCatalogResponse> {
    const request = new HyperfluidRequest("GET", "/api/v1/unified-catalog");

    request.setQueryParam("harbor_id", options?.harborId);
    return request.send(
      this.requestCtx,
      UnifiedCatalogResponseSerializer.parse,
      requestOptions
    );
  }
}
