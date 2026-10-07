// this file is @generated

import {
  type DeletePreviewResponse,
  DeletePreviewResponseSerializer,
} from "../models/deletePreviewResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The faker delete table preview operations, reached through the client's `fakerDeleteTablePreview`. */
export class FakerDeleteTablePreview {
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/data-containers/faker/{data_container_id}/tables/{table_id}/delete-preview`. */
  public deletePreviewDataContainerFakerTable(
    dataContainerId: string,
    tableId: string,
    requestOptions?: RequestOptions
  ): APIPromise<DeletePreviewResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/data-containers/faker/{data_container_id}/tables/{table_id}/delete-preview"
    );

    request.setStyledPathParam("data_container_id", dataContainerId, "simple", false);
    request.setStyledPathParam("table_id", tableId, "simple", false);
    return request.send(
      this.requestCtx,
      DeletePreviewResponseSerializer.parse,
      requestOptions
    );
  }
}
