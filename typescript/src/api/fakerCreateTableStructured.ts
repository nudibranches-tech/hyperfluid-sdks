// this file is @generated

import {
  type CreateFakerTableStructuredRequest,
  CreateFakerTableStructuredRequestSerializer,
} from "../models/createFakerTableStructuredRequest.js";
import {
  type FakerTableOverview,
  FakerTableOverviewSerializer,
} from "../models/fakerTableOverview.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The faker create table structured operations, reached through the client's `fakerCreateTableStructured`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class FakerCreateTableStructured {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `POST /api/v1/data-containers/faker/{data_container_id}/schemas/{schema_id}/tables/structured`. */
  public createFakerTableStructured(
    dataContainerId: string,
    schemaId: string,
    createFakerTableStructuredRequest: CreateFakerTableStructuredRequest,
    requestOptions?: RequestOptions
  ): APIPromise<FakerTableOverview> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/data-containers/faker/{data_container_id}/schemas/{schema_id}/tables/structured"
    );

    request.setStyledPathParam("data_container_id", dataContainerId, "simple", false);
    request.setStyledPathParam("schema_id", schemaId, "simple", false);
    request.setBody(
      CreateFakerTableStructuredRequestSerializer.serialize(
        createFakerTableStructuredRequest
      )
    );
    return request.send(
      this.requestCtx,
      FakerTableOverviewSerializer.parse,
      requestOptions
    );
  }
}
