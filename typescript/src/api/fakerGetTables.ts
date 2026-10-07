// this file is @generated

import {
  type GetFakerTablesResponse,
  GetFakerTablesResponseSerializer,
} from "../models/getFakerTablesResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The faker get tables operations, reached through the client's `fakerGetTables`. */
export class FakerGetTables {
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/data-containers/faker/{data_container_id}/tables`. */
  public listDataContainerFakerTables(
    dataContainerId: string,
    requestOptions?: RequestOptions
  ): APIPromise<GetFakerTablesResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/data-containers/faker/{data_container_id}/tables"
    );

    request.setStyledPathParam("data_container_id", dataContainerId, "simple", false);
    return request.send(
      this.requestCtx,
      GetFakerTablesResponseSerializer.parse,
      requestOptions
    );
  }
}
