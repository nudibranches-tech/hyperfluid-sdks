// this file is @generated

import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The iceberg delete table operations, reached through the client's `icebergDeleteTable`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class IcebergDeleteTable {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * Drops an Iceberg table and its declaration.
   *
   * Runs with the caller's own privileges: a refused drop changes nothing.
   */
  public deleteDataContainerIcebergSchemaTable(
    dataContainerId: string,
    schemaName: string,
    tableName: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/data-containers/iceberg/{data_container_id}/schemas/{schema_name}/tables/{table_name}"
    );

    request.setStyledPathParam("data_container_id", dataContainerId, "simple", false);
    request.setPathParam("schema_name", schemaName);
    request.setPathParam("table_name", tableName);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
