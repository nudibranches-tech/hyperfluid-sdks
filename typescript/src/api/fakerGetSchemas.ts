// this file is @generated

import {
  type GetFakerSchemaResponse,
  GetFakerSchemaResponseSerializer,
} from "../models/getFakerSchemaResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The faker get schemas operations, reached through the client's `fakerGetSchemas`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class FakerGetSchemas {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/data-containers/faker/{data_container_id}/schemas`. */
  public listDataContainerFakerSchemas(
    dataContainerId: string,
    requestOptions?: RequestOptions
  ): APIPromise<GetFakerSchemaResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/data-containers/faker/{data_container_id}/schemas"
    );

    request.setStyledPathParam("data_container_id", dataContainerId, "simple", false);
    return request.send(
      this.requestCtx,
      GetFakerSchemaResponseSerializer.parse,
      requestOptions
    );
  }
}
