// this file is @generated

import {
  type DataDockInternetExposureResponse,
  DataDockInternetExposureResponseSerializer,
} from "../models/dataDockInternetExposureResponse.js";
import {
  type UpdateDataDockInternetExposureRequestBody,
  UpdateDataDockInternetExposureRequestBodySerializer,
} from "../models/updateDataDockInternetExposureRequestBody.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The super internet exposure handlers operations, reached through the client's `superInternetExposureHandlers`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class SuperInternetExposureHandlers {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/data-docks/{data_dock_id}/internet-exposure`. */
  public retrieveDataDockInternetExposure(
    dataDockId: string,
    requestOptions?: RequestOptions
  ): APIPromise<DataDockInternetExposureResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/data-docks/{data_dock_id}/internet-exposure"
    );

    request.setStyledPathParam("data_dock_id", dataDockId, "simple", false);
    return request.send(
      this.requestCtx,
      DataDockInternetExposureResponseSerializer.parse,
      requestOptions
    );
  }

  /** `PUT /api/v1/data-docks/{data_dock_id}/internet-exposure`. */
  public updateDataDockInternetExposure(
    dataDockId: string,
    updateDataDockInternetExposureRequestBody: UpdateDataDockInternetExposureRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/data-docks/{data_dock_id}/internet-exposure"
    );

    request.setStyledPathParam("data_dock_id", dataDockId, "simple", false);
    request.setBody(
      UpdateDataDockInternetExposureRequestBodySerializer.serialize(
        updateDataDockInternetExposureRequestBody
      )
    );
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
