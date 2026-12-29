// this file is @generated

import {
  type DeployFlinkSqlJobRequest,
  DeployFlinkSqlJobRequestSerializer,
} from "../models/deployFlinkSqlJobRequest.js";
import {
  type FlinkHfDeploymentResponse,
  FlinkHfDeploymentResponseSerializer,
} from "../models/flinkHfDeploymentResponse.js";
import {
  type FlinkSqlCatalogsResponse,
  FlinkSqlCatalogsResponseSerializer,
} from "../models/flinkSqlCatalogsResponse.js";
import { FlinkSqlSessions } from "./flinkSqlSessions.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The flink sql operations, reached through the client's `flinkSql`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class FlinkSql {
  private _sessions?: FlinkSqlSessions;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The sessions operations. */
  public get sessions(): FlinkSqlSessions {
    this._sessions ??= new FlinkSqlSessions(this.requestCtx);
    return this._sessions;
  }

  /** `GET /api/v1/flink-deployments/{deployment_id}/sql/catalogs`. */
  public listFlinkDeploymentSqlCatalogs(
    deploymentId: string,
    requestOptions?: RequestOptions
  ): APIPromise<FlinkSqlCatalogsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/flink-deployments/{deployment_id}/sql/catalogs"
    );

    request.setStyledPathParam("deployment_id", deploymentId, "simple", false);
    return request.send(
      this.requestCtx,
      FlinkSqlCatalogsResponseSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/flink-deployments/{deployment_id}/sql/deploy`. */
  public sqlDeployFlinkDeployment(
    deploymentId: string,
    deployFlinkSqlJobRequest: DeployFlinkSqlJobRequest,
    requestOptions?: RequestOptions
  ): APIPromise<FlinkHfDeploymentResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/flink-deployments/{deployment_id}/sql/deploy"
    );

    request.setStyledPathParam("deployment_id", deploymentId, "simple", false);
    request.setBody(
      DeployFlinkSqlJobRequestSerializer.serialize(deployFlinkSqlJobRequest)
    );
    return request.send(
      this.requestCtx,
      FlinkHfDeploymentResponseSerializer.parse,
      requestOptions
    );
  }
}
