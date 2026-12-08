// this file is @generated

import {
  type DataDockSearchRequest,
  DataDockSearchRequestSerializer,
} from "../models/dataDockSearchRequest.js";
import {
  type DataDockSearchResponse,
  DataDockSearchResponseSerializer,
} from "../models/dataDockSearchResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The super search handlers operations, reached through the client's `superSearchHandlers`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class SuperSearchHandlers {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `POST /api/v1/data-docks/{data_dock_id}/search`. */
  public searchDataDock(
    dataDockId: string,
    dataDockSearchRequest: DataDockSearchRequest,
    requestOptions?: RequestOptions
  ): APIPromise<DataDockSearchResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/data-docks/{data_dock_id}/search"
    );

    request.setStyledPathParam("data_dock_id", dataDockId, "simple", false);
    request.setBody(DataDockSearchRequestSerializer.serialize(dataDockSearchRequest));
    return request.send(
      this.requestCtx,
      DataDockSearchResponseSerializer.parse,
      requestOptions
    );
  }
}
