// this file is @generated

import {
  type GetFakerTableResponse,
  GetFakerTableResponseSerializer,
} from "../models/getFakerTableResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The faker get table operations, reached through the client's `fakerGetTable`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class FakerGetTable {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/data-containers/faker/{data_container_id}/tables/{table_id}`. */
  public retrieveDataContainerFakerTable(
    dataContainerId: string,
    tableId: string,
    requestOptions?: RequestOptions
  ): APIPromise<GetFakerTableResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/data-containers/faker/{data_container_id}/tables/{table_id}"
    );

    request.setStyledPathParam("data_container_id", dataContainerId, "simple", false);
    request.setStyledPathParam("table_id", tableId, "simple", false);
    return request.send(
      this.requestCtx,
      GetFakerTableResponseSerializer.parse,
      requestOptions
    );
  }
}
