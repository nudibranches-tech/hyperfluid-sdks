// this file is @generated

import {
  type CreateIcebergDataContainerRequestBody,
  CreateIcebergDataContainerRequestBodySerializer,
} from "../models/createIcebergDataContainerRequestBody.js";
import {
  type DataContainerOverview,
  DataContainerOverviewSerializer,
} from "../models/dataContainerOverview.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The iceberg create iceberg data container operations, reached through the client's `icebergCreateIcebergDataContainer`. */
export class IcebergCreateIcebergDataContainer {
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `POST /api/v1/data-containers/iceberg`. */
  public createIcebergDataContainer(
    createIcebergDataContainerRequestBody: CreateIcebergDataContainerRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<DataContainerOverview> {
    const request = new HyperfluidRequest("POST", "/api/v1/data-containers/iceberg");

    request.setBody(
      CreateIcebergDataContainerRequestBodySerializer.serialize(
        createIcebergDataContainerRequestBody
      )
    );
    return request.send(
      this.requestCtx,
      DataContainerOverviewSerializer.parse,
      requestOptions
    );
  }
}
