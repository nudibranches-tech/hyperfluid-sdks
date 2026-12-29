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

/**
 * The iceberg create iceberg data container operations, reached through the client's `icebergCreateIcebergDataContainer`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class IcebergCreateIcebergDataContainer {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * Create an Iceberg data container, and wait for its catalog to be ready.
   *
   * Deprecated: `POST /api/v1/data-docks/{data_dock_id}/catalogs` declares the
   * same catalog without blocking.
   *
   * @deprecated
   */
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
