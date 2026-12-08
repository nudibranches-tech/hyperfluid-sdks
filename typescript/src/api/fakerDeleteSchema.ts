// this file is @generated

import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The faker delete schema operations, reached through the client's `fakerDeleteSchema`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class FakerDeleteSchema {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `DELETE /api/v1/data-containers/faker/{data_container_id}/schemas/{schema_id}`. */
  public deleteDataContainerFakerSchema(
    dataContainerId: string,
    schemaId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/data-containers/faker/{data_container_id}/schemas/{schema_id}"
    );

    request.setStyledPathParam("data_container_id", dataContainerId, "simple", false);
    request.setStyledPathParam("schema_id", schemaId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
