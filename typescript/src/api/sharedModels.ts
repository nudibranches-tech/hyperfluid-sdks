// this file is @generated

import {
  type SharedModelResponse,
  SharedModelResponseSerializer,
} from "../models/sharedModelResponse.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The shared models operations, reached through the client's `sharedModels`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class SharedModels {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/shared-models`. */
  public list(requestOptions?: RequestOptions): APIPromise<SharedModelResponse[]> {
    const request = new HyperfluidRequest("GET", "/api/v1/shared-models");

    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          SharedModelResponseSerializer.parse(item, decodePath(p, i))
        ),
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
