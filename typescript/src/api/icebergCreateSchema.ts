// this file is @generated

import {
  type CreateMedallionSchemaRequest,
  CreateMedallionSchemaRequestSerializer,
} from "../models/createMedallionSchemaRequest.js";
import {
  type IcebergSchemaMetadata,
  IcebergSchemaMetadataSerializer,
} from "../models/icebergSchemaMetadata.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The iceberg create schema operations, reached through the client's `icebergCreateSchema`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class IcebergCreateSchema {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `POST /api/v1/data-containers/iceberg/{data_container_id}/schemas`. */
  public createDataContainerIcebergSchema(
    dataContainerId: string,
    createMedallionSchemaRequest: CreateMedallionSchemaRequest,
    requestOptions?: RequestOptions
  ): APIPromise<IcebergSchemaMetadata> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/data-containers/iceberg/{data_container_id}/schemas"
    );

    request.setStyledPathParam("data_container_id", dataContainerId, "simple", false);
    request.setBody(
      CreateMedallionSchemaRequestSerializer.serialize(createMedallionSchemaRequest)
    );
    return request.send(
      this.requestCtx,
      IcebergSchemaMetadataSerializer.parse,
      requestOptions
    );
  }
}
