// this file is @generated

import {
  type CreateFakerSchemaRequest,
  CreateFakerSchemaRequestSerializer,
} from "../models/createFakerSchemaRequest.js";
import {
  type FakerSchemaOverview,
  FakerSchemaOverviewSerializer,
} from "../models/fakerSchemaOverview.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The faker create schema operations, reached through the client's `fakerCreateSchema`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class FakerCreateSchema {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `POST /api/v1/data-containers/faker/{data_container_id}/schemas`. */
  public createDataContainerFakerSchema(
    dataContainerId: string,
    createFakerSchemaRequest: CreateFakerSchemaRequest,
    requestOptions?: RequestOptions
  ): APIPromise<FakerSchemaOverview> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/data-containers/faker/{data_container_id}/schemas"
    );

    request.setStyledPathParam("data_container_id", dataContainerId, "simple", false);
    request.setBody(
      CreateFakerSchemaRequestSerializer.serialize(createFakerSchemaRequest)
    );
    return request.send(
      this.requestCtx,
      FakerSchemaOverviewSerializer.parse,
      requestOptions
    );
  }
}
