// this file is @generated

import { type TrinoMetadata, TrinoMetadataSerializer } from "../models/trinoMetadata.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The data docks catalog operations, reached through the client's `dataDocks.catalog`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class DataDocksCatalog {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The part of the stored catalog the caller may see on the dock. */
  public retrieve(
    dataDockId: string,
    requestOptions?: RequestOptions
  ): APIPromise<TrinoMetadata> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/data-docks/{data_dock_id}/catalog"
    );

    request.setStyledPathParam("data_dock_id", dataDockId, "simple", false);
    return request.send(this.requestCtx, TrinoMetadataSerializer.parse, requestOptions);
  }

  /** `POST /api/v1/data-docks/{data_dock_id}/catalog/refresh`. */
  public refresh(dataDockId: string, requestOptions?: RequestOptions): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/data-docks/{data_dock_id}/catalog/refresh"
    );

    request.setStyledPathParam("data_dock_id", dataDockId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
