// this file is @generated

import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The faker delete table operations, reached through the client's `fakerDeleteTable`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class FakerDeleteTable {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `DELETE /api/v1/data-containers/faker/{data_container_id}/tables/{table_id}`. */
  public deleteDataContainerFakerTable(
    dataContainerId: string,
    tableId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/data-containers/faker/{data_container_id}/tables/{table_id}"
    );

    request.setStyledPathParam("data_container_id", dataContainerId, "simple", false);
    request.setStyledPathParam("table_id", tableId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
