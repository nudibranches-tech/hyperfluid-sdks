// this file is @generated

import {
  type BifrostFeatureStatusResponse,
  BifrostFeatureStatusResponseSerializer,
} from "../models/bifrostFeatureStatusResponse.js";
import {
  type BifrostInfoResponse,
  BifrostInfoResponseSerializer,
} from "../models/bifrostInfoResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The bifrost operations, reached through the client's `bifrost`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class Bifrost {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** Handler to get the current Bifrost feature configuration */
  public listFeatures(
    requestOptions?: RequestOptions
  ): APIPromise<BifrostFeatureStatusResponse> {
    const request = new HyperfluidRequest("GET", "/api/v1/bifrost/features");

    request.setSecurity([]);
    return request.send(
      this.requestCtx,
      BifrostFeatureStatusResponseSerializer.parse,
      requestOptions
    );
  }

  /** Handler to get Bifrost connection endpoints (REST / pgwire / GraphQL). */
  public retrieveInfo(requestOptions?: RequestOptions): APIPromise<BifrostInfoResponse> {
    const request = new HyperfluidRequest("GET", "/api/v1/bifrost/info");

    request.setSecurity([]);
    return request.send(
      this.requestCtx,
      BifrostInfoResponseSerializer.parse,
      requestOptions
    );
  }
}
