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

/**
 * The faker delete schema preview operations, reached through the client's `fakerDeleteSchemaPreview`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class FakerDeleteSchemaPreview {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/data-containers/faker/{data_container_id}/schemas/{schema_id}/delete-preview`. */
  public deletePreviewDataContainerFakerSchema(
    dataContainerId: string,
    schemaId: string,
    requestOptions?: RequestOptions
  ): APIPromise<DeletePreviewResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/data-containers/faker/{data_container_id}/schemas/{schema_id}/delete-preview"
    );

    request.setStyledPathParam("data_container_id", dataContainerId, "simple", false);
    request.setStyledPathParam("schema_id", schemaId, "simple", false);
    return request.send(
      this.requestCtx,
      DeletePreviewResponseSerializer.parse,
      requestOptions
    );
  }
}
