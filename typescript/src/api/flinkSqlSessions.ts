// this file is @generated

import {
  type ExecuteFlinkSqlStatementRequest,
  ExecuteFlinkSqlStatementRequestSerializer,
} from "../models/executeFlinkSqlStatementRequest.js";
import {
  type ExecuteFlinkSqlStatementResponse,
  ExecuteFlinkSqlStatementResponseSerializer,
} from "../models/executeFlinkSqlStatementResponse.js";
import {
  type FlinkSqlResultsResponse,
  FlinkSqlResultsResponseSerializer,
} from "../models/flinkSqlResultsResponse.js";
import {
  type OpenFlinkSqlSessionResponse,
  OpenFlinkSqlSessionResponseSerializer,
} from "../models/openFlinkSqlSessionResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `listOperationResults`. */
export interface FlinkSqlSessionsListOperationResultsOptions {
  /** The `next_token` of the previous page; absent for the first. */
  token?: string | undefined;
}

/**
 * The flink sql sessions operations, reached through the client's `flinkSql.sessions`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class FlinkSqlSessions {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `POST /api/v1/flink-deployments/{deployment_id}/sql/sessions`. */
  public create(
    deploymentId: string,
    requestOptions?: RequestOptions
  ): APIPromise<OpenFlinkSqlSessionResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/flink-deployments/{deployment_id}/sql/sessions"
    );

    request.setStyledPathParam("deployment_id", deploymentId, "simple", false);
    return request.send(
      this.requestCtx,
      OpenFlinkSqlSessionResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}`. */
  public close(
    deploymentId: string,
    sessionId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}"
    );

    request.setStyledPathParam("deployment_id", deploymentId, "simple", false);
    request.setStyledPathParam("session_id", sessionId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `GET /api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}/operations/{operation_id}/results`. */
  public listOperationResults(
    deploymentId: string,
    sessionId: string,
    operationId: string,
    options?: FlinkSqlSessionsListOperationResultsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<FlinkSqlResultsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}/operations/{operation_id}/results"
    );

    request.setStyledPathParam("deployment_id", deploymentId, "simple", false);
    request.setStyledPathParam("session_id", sessionId, "simple", false);
    request.setStyledPathParam("operation_id", operationId, "simple", false);
    request.setQueryParam("token", options?.token);
    return request.send(
      this.requestCtx,
      FlinkSqlResultsResponseSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}/statements`. */
  public createStatement(
    deploymentId: string,
    sessionId: string,
    executeFlinkSqlStatementRequest: ExecuteFlinkSqlStatementRequest,
    requestOptions?: RequestOptions
  ): APIPromise<ExecuteFlinkSqlStatementResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}/statements"
    );

    request.setStyledPathParam("deployment_id", deploymentId, "simple", false);
    request.setStyledPathParam("session_id", sessionId, "simple", false);
    request.setBody(
      ExecuteFlinkSqlStatementRequestSerializer.serialize(executeFlinkSqlStatementRequest)
    );
    return request.send(
      this.requestCtx,
      ExecuteFlinkSqlStatementResponseSerializer.parse,
      requestOptions
    );
  }
}
