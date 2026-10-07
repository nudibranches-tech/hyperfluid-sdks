// this file is @generated

import {
  type CreateIcebergTableMetadataRequest,
  CreateIcebergTableMetadataRequestSerializer,
} from "../models/createIcebergTableMetadataRequest.js";
import {
  type IcebergTableMetadata,
  IcebergTableMetadataSerializer,
} from "../models/icebergTableMetadata.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The iceberg create table operations, reached through the client's `icebergCreateTable`. */
export class IcebergCreateTable {
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `POST /api/v1/data-containers/iceberg/{data_container_id}/tables`. */
  public createDataContainerIcebergTable(
    dataContainerId: string,
    createIcebergTableMetadataRequest: CreateIcebergTableMetadataRequest,
    requestOptions?: RequestOptions
  ): APIPromise<IcebergTableMetadata> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/data-containers/iceberg/{data_container_id}/tables"
    );

    request.setStyledPathParam("data_container_id", dataContainerId, "simple", false);
    request.setBody(
      CreateIcebergTableMetadataRequestSerializer.serialize(
        createIcebergTableMetadataRequest
      )
    );
    return request.send(
      this.requestCtx,
      IcebergTableMetadataSerializer.parse,
      requestOptions
    );
  }
}
