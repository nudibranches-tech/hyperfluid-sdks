// this file is @generated

import {
  type PostgresqlConnectorDetail,
  PostgresqlConnectorDetailSerializer,
} from "../models/postgresqlConnectorDetail.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The postgresql get postgresql data container operations, reached through the client's `postgresqlGetPostgresqlDataContainer`. */
export class PostgresqlGetPostgresqlDataContainer {
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/data-containers/postgresql/{data_container_id}`. */
  public retrieveDataContainerPostgresql(
    dataContainerId: string,
    requestOptions?: RequestOptions
  ): APIPromise<PostgresqlConnectorDetail> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/data-containers/postgresql/{data_container_id}"
    );

    request.setStyledPathParam("data_container_id", dataContainerId, "simple", false);
    return request.send(
      this.requestCtx,
      PostgresqlConnectorDetailSerializer.parse,
      requestOptions
    );
  }
}
