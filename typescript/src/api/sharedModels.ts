// this file is @generated

import {
  type SharedModelResponse,
  SharedModelResponseSerializer,
} from "../models/sharedModelResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The shared models operations, reached through the client's `sharedModels`. */
export class SharedModels {
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/shared-models`. */
  public list(requestOptions?: RequestOptions): APIPromise<SharedModelResponse[]> {
    const request = new HyperfluidRequest("GET", "/api/v1/shared-models");

    return request.send(
      this.requestCtx,
      (json: any[]) => json.map((item) => SharedModelResponseSerializer.parse(item)),
      requestOptions
    );
  }

  /** `GET /api/v1/shared-models/{name}`. */
  public retrieve(
    name: string,
    requestOptions?: RequestOptions
  ): APIPromise<SharedModelResponse> {
    const request = new HyperfluidRequest("GET", "/api/v1/shared-models/{name}");

    request.setPathParam("name", name);
    return request.send(
      this.requestCtx,
      SharedModelResponseSerializer.parse,
      requestOptions
    );
  }
}
