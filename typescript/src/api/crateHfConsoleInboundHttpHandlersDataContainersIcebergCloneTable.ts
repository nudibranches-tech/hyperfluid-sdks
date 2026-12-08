// this file is @generated

import {
  type CloneIcebergTableRequestBody,
  CloneIcebergTableRequestBodySerializer,
} from "../models/cloneIcebergTableRequestBody.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The crate hf console inbound http handlers data containers iceberg clone table operations, reached through the client's `crateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `POST /api/v1/data-containers/iceberg/{data_container_id}/tables/clone`. */
  public tablesCloneDataContainerIceberg(
    dataContainerId: string,
    cloneIcebergTableRequestBody: CloneIcebergTableRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/data-containers/iceberg/{data_container_id}/tables/clone"
    );

    request.setStyledPathParam("data_container_id", dataContainerId, "simple", false);
    request.setBody(
      CloneIcebergTableRequestBodySerializer.serialize(cloneIcebergTableRequestBody)
    );
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
