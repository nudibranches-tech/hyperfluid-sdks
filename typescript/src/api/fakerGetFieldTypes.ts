// this file is @generated

import {
  type GetFakerFieldTypesResponse,
  GetFakerFieldTypesResponseSerializer,
} from "../models/getFakerFieldTypesResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The faker get field types operations, reached through the client's `fakerGetFieldTypes`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class FakerGetFieldTypes {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/data-containers/faker/field-types`. */
  public listDataContainersFakerFieldTypes(
    requestOptions?: RequestOptions
  ): APIPromise<GetFakerFieldTypesResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/data-containers/faker/field-types"
    );

    return request.send(
      this.requestCtx,
      GetFakerFieldTypesResponseSerializer.parse,
      requestOptions
    );
  }
}
