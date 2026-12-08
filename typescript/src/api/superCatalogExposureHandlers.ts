// this file is @generated

import {
  type CatalogExposureResponse,
  CatalogExposureResponseSerializer,
} from "../models/catalogExposureResponse.js";
import {
  type UpdateCatalogExposureRequestBody,
  UpdateCatalogExposureRequestBodySerializer,
} from "../models/updateCatalogExposureRequestBody.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The super catalog exposure handlers operations, reached through the client's `superCatalogExposureHandlers`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class SuperCatalogExposureHandlers {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}/exposure`. */
  public retrieveDataDockCatalogExposure(
    dataDockId: string,
    catalogName: string,
    requestOptions?: RequestOptions
  ): APIPromise<CatalogExposureResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}/exposure"
    );

    request.setStyledPathParam("data_dock_id", dataDockId, "simple", false);
    request.setPathParam("catalog_name", catalogName);
    return request.send(
      this.requestCtx,
      CatalogExposureResponseSerializer.parse,
      requestOptions
    );
  }

  /** `PUT /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}/exposure`. */
  public updateDataDockCatalogExposure(
    dataDockId: string,
    catalogName: string,
    updateCatalogExposureRequestBody: UpdateCatalogExposureRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}/exposure"
    );

    request.setStyledPathParam("data_dock_id", dataDockId, "simple", false);
    request.setPathParam("catalog_name", catalogName);
    request.setBody(
      UpdateCatalogExposureRequestBodySerializer.serialize(
        updateCatalogExposureRequestBody
      )
    );
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
