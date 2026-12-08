// this file is @generated

import {
  type CreateFakerTableRequest,
  CreateFakerTableRequestSerializer,
} from "../models/createFakerTableRequest.js";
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
 * The faker create table operations, reached through the client's `fakerCreateTable`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class FakerCreateTable {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `POST /api/v1/data-containers/faker/{data_container_id}/schemas/{schema_id}/tables`. */
  public createDataContainerFakerSchemaTable(
    dataContainerId: string,
    schemaId: string,
    createFakerTableRequest: CreateFakerTableRequest,
    requestOptions?: RequestOptions
  ): APIPromise<FakerTableOverview> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/data-containers/faker/{data_container_id}/schemas/{schema_id}/tables"
    );

    request.setStyledPathParam("data_container_id", dataContainerId, "simple", false);
    request.setStyledPathParam("schema_id", schemaId, "simple", false);
    request.setBody(CreateFakerTableRequestSerializer.serialize(createFakerTableRequest));
    return request.send(
      this.requestCtx,
      FakerTableOverviewSerializer.parse,
      requestOptions
    );
  }
}
