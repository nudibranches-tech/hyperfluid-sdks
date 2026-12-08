// this file is @generated

import {
  type IcebergTableResponseData,
  IcebergTableResponseDataSerializer,
} from "../models/icebergTableResponseData.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The iceberg get tables operations, reached through the client's `icebergGetTables`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class IcebergGetTables {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/data-containers/iceberg/{data_container_id}/tables`. */
  public listDataContainerIcebergTables(
    dataContainerId: string,
    requestOptions?: RequestOptions
  ): APIPromise<IcebergTableResponseData[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/data-containers/iceberg/{data_container_id}/tables"
    );

    request.setStyledPathParam("data_container_id", dataContainerId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          IcebergTableResponseDataSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }
}
