// this file is @generated

import {
  type IcebergConnectorDataContainer,
  IcebergConnectorDataContainerSerializer,
} from "../models/icebergConnectorDataContainer.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The iceberg get iceberg data container operations, reached through the client's `icebergGetIcebergDataContainer`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class IcebergGetIcebergDataContainer {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/data-containers/iceberg/{data_container_id}`. */
  public retrieveDataContainerIceberg(
    dataContainerId: string,
    requestOptions?: RequestOptions
  ): APIPromise<IcebergConnectorDataContainer> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/data-containers/iceberg/{data_container_id}"
    );

    request.setStyledPathParam("data_container_id", dataContainerId, "simple", false);
    return request.send(
      this.requestCtx,
      IcebergConnectorDataContainerSerializer.parse,
      requestOptions
    );
  }
}
