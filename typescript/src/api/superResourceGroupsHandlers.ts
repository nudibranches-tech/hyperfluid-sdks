// this file is @generated

import {
  type DataDockResourceGroupsResponse,
  DataDockResourceGroupsResponseSerializer,
} from "../models/dataDockResourceGroupsResponse.js";
import {
  type UpdateDataDockResourceGroupsRequestBody,
  UpdateDataDockResourceGroupsRequestBodySerializer,
} from "../models/updateDataDockResourceGroupsRequestBody.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The super resource groups handlers operations, reached through the client's `superResourceGroupsHandlers`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class SuperResourceGroupsHandlers {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/data-docks/{data_dock_id}/resource-groups`. */
  public listDataDockResourceGroups(
    dataDockId: string,
    requestOptions?: RequestOptions
  ): APIPromise<DataDockResourceGroupsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/data-docks/{data_dock_id}/resource-groups"
    );

    request.setStyledPathParam("data_dock_id", dataDockId, "simple", false);
    return request.send(
      this.requestCtx,
      DataDockResourceGroupsResponseSerializer.parse,
      requestOptions
    );
  }

  /** `PUT /api/v1/data-docks/{data_dock_id}/resource-groups`. */
  public updateDataDockResourceGroups(
    dataDockId: string,
    updateDataDockResourceGroupsRequestBody: UpdateDataDockResourceGroupsRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/data-docks/{data_dock_id}/resource-groups"
    );

    request.setStyledPathParam("data_dock_id", dataDockId, "simple", false);
    request.setBody(
      UpdateDataDockResourceGroupsRequestBodySerializer.serialize(
        updateDataDockResourceGroupsRequestBody
      )
    );
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
