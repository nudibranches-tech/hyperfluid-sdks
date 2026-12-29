// this file is @generated

import {
  type CreatePostgresqlDataContainerRequestBody,
  CreatePostgresqlDataContainerRequestBodySerializer,
} from "../models/createPostgresqlDataContainerRequestBody.js";
import {
  type DataContainerOverview,
  DataContainerOverviewSerializer,
} from "../models/dataContainerOverview.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The postgresql create postgresql data container operations, reached through the client's `postgresqlCreatePostgresqlDataContainer`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class PostgresqlCreatePostgresqlDataContainer {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * Create a PostgreSQL data container, and wait for its catalog to be ready.
   *
   * Deprecated: `POST /api/v1/data-docks/{data_dock_id}/catalogs` declares the
   * same catalog without blocking.
   *
   * @deprecated
   */
  public createPostgresqlDataContainer(
    createPostgresqlDataContainerRequestBody: CreatePostgresqlDataContainerRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<DataContainerOverview> {
    const request = new HyperfluidRequest("POST", "/api/v1/data-containers/postgresql");

    request.setBody(
      CreatePostgresqlDataContainerRequestBodySerializer.serialize(
        createPostgresqlDataContainerRequestBody
      )
    );
    return request.send(
      this.requestCtx,
      DataContainerOverviewSerializer.parse,
      requestOptions
    );
  }
}
