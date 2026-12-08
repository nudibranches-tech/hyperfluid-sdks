// this file is @generated

import {
  type IcebergColumnDefinition,
  IcebergColumnDefinitionSerializer,
} from "../models/icebergColumnDefinition.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The iceberg get table columns operations, reached through the client's `icebergGetTableColumns`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class IcebergGetTableColumns {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * Returns the live column definitions for a Trino table, formatted so the
   * "Adopt as CRD" UI flow can prefill its editor and POST straight into the
   * structured `create_table` endpoint. Lives separately from `get_tables` so
   * the expensive per-column introspection isn't paid on every list refresh.
   */
  public listDataContainerIcebergSchemaTableColumns(
    dataContainerId: string,
    schemaName: string,
    tableName: string,
    requestOptions?: RequestOptions
  ): APIPromise<IcebergColumnDefinition[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/data-containers/iceberg/{data_container_id}/schemas/{schema_name}/tables/{table_name}/columns"
    );

    request.setStyledPathParam("data_container_id", dataContainerId, "simple", false);
    request.setPathParam("schema_name", schemaName);
    request.setPathParam("table_name", tableName);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          IcebergColumnDefinitionSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }
}
