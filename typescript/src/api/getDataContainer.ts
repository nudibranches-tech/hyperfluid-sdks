// this file is @generated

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
 * The get data container operations, reached through the client's `getDataContainer`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class GetDataContainer {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/data-containers/{data_container_id}`. */
  public retrieveDataContainer(
    dataContainerId: string,
    requestOptions?: RequestOptions
  ): APIPromise<DataContainerOverview> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/data-containers/{data_container_id}"
    );

    request.setStyledPathParam("data_container_id", dataContainerId, "simple", false);
    return request.send(
      this.requestCtx,
      DataContainerOverviewSerializer.parse,
      requestOptions
    );
  }
}
