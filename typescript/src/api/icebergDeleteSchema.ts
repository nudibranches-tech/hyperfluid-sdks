// this file is @generated

import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The iceberg delete schema operations, reached through the client's `icebergDeleteSchema`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class IcebergDeleteSchema {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `DELETE /api/v1/data-containers/iceberg/{data_container_id}/schemas/{schema_name}`. */
  public deleteDataContainerIcebergSchema(
    dataContainerId: string,
    schemaName: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/data-containers/iceberg/{data_container_id}/schemas/{schema_name}"
    );

    request.setStyledPathParam("data_container_id", dataContainerId, "simple", false);
    request.setPathParam("schema_name", schemaName);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
