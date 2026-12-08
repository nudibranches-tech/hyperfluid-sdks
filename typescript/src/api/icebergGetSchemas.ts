// this file is @generated

import {
  type IcebergSchemaMetadata,
  IcebergSchemaMetadataSerializer,
} from "../models/icebergSchemaMetadata.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The iceberg get schemas operations, reached through the client's `icebergGetSchemas`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class IcebergGetSchemas {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/data-containers/iceberg/{data_container_id}/schemas`. */
  public listDataContainerIcebergSchemas(
    dataContainerId: string,
    requestOptions?: RequestOptions
  ): APIPromise<IcebergSchemaMetadata[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/data-containers/iceberg/{data_container_id}/schemas"
    );

    request.setStyledPathParam("data_container_id", dataContainerId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          IcebergSchemaMetadataSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }
}
