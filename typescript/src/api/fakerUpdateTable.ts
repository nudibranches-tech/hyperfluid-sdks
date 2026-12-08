// this file is @generated

import {
  type FakerTableOverview,
  FakerTableOverviewSerializer,
} from "../models/fakerTableOverview.js";
import {
  type UpdateFakerTableRequest,
  UpdateFakerTableRequestSerializer,
} from "../models/updateFakerTableRequest.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The faker update table operations, reached through the client's `fakerUpdateTable`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class FakerUpdateTable {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `PUT /api/v1/data-containers/faker/{data_container_id}/tables/{table_id}`. */
  public updateDataContainerFakerTable(
    dataContainerId: string,
    tableId: string,
    updateFakerTableRequest: UpdateFakerTableRequest,
    requestOptions?: RequestOptions
  ): APIPromise<FakerTableOverview> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/data-containers/faker/{data_container_id}/tables/{table_id}"
    );

    request.setStyledPathParam("data_container_id", dataContainerId, "simple", false);
    request.setStyledPathParam("table_id", tableId, "simple", false);
    request.setBody(UpdateFakerTableRequestSerializer.serialize(updateFakerTableRequest));
    return request.send(
      this.requestCtx,
      FakerTableOverviewSerializer.parse,
      requestOptions
    );
  }
}
