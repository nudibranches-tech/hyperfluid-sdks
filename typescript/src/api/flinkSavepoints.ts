// this file is @generated

import {
  type FlinkHfDeploymentResponse,
  FlinkHfDeploymentResponseSerializer,
} from "../models/flinkHfDeploymentResponse.js";
import {
  type FlinkHfSavepointResponse,
  FlinkHfSavepointResponseSerializer,
} from "../models/flinkHfSavepointResponse.js";
import {
  type FlinkHfSavepointsPage,
  FlinkHfSavepointsPageSerializer,
} from "../models/flinkHfSavepointsPage.js";
import {
  type RestoreFlinkHfDeploymentRequest,
  RestoreFlinkHfDeploymentRequestSerializer,
} from "../models/restoreFlinkHfDeploymentRequest.js";
import {
  type TriggerFlinkHfSavepointRequest,
  TriggerFlinkHfSavepointRequestSerializer,
} from "../models/triggerFlinkHfSavepointRequest.js";
import type { APIPromise } from "../apiPromise.js";
import { PagePromise } from "../pagination.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `listFlinkDeploymentSavepoints`. */
export interface FlinkSavepointsListFlinkDeploymentSavepointsOptions {
  page?: number | undefined;
  limit?: number | undefined;
}

/**
 * The flink savepoints operations, reached through the client's `flinkSavepoints`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class FlinkSavepoints {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `POST /api/v1/flink-deployments/{deployment_id}/restore`. */
  public restoreFlinkDeployment(
    deploymentId: string,
    restoreFlinkHfDeploymentRequest: RestoreFlinkHfDeploymentRequest,
    requestOptions?: RequestOptions
  ): APIPromise<FlinkHfDeploymentResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/flink-deployments/{deployment_id}/restore"
    );

    request.setStyledPathParam("deployment_id", deploymentId, "simple", false);
    request.setBody(
      RestoreFlinkHfDeploymentRequestSerializer.serialize(restoreFlinkHfDeploymentRequest)
    );
    return request.send(
      this.requestCtx,
      FlinkHfDeploymentResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * `GET /api/v1/flink-deployments/{deployment_id}/savepoints`.
   *
   * Await it for the first page: the response body, its properties read on the page, with
   * `items`, `hasNextPage()`, `getNextPage()` and `iterPages()`. Or iterate it with `for await`
   * over every item of every page, fetched on demand.
   */
  public listFlinkDeploymentSavepoints(
    deploymentId: string,
    options?: FlinkSavepointsListFlinkDeploymentSavepointsOptions,
    requestOptions?: RequestOptions
  ): PagePromise<FlinkHfSavepointsPage, FlinkHfSavepointResponse> {
    return new PagePromise<FlinkHfSavepointsPage, FlinkHfSavepointResponse>(
      {
        style: "page",
        items: (page) => page.data,
        firstPage: 0,
        fetch: (page) =>
          this.#listFlinkDeploymentSavepoints(
            deploymentId,
            { ...options, page: page },
            requestOptions
          ),
      },
      options?.page
    );
  }

  #listFlinkDeploymentSavepoints(
    deploymentId: string,
    options?: FlinkSavepointsListFlinkDeploymentSavepointsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<FlinkHfSavepointsPage> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/flink-deployments/{deployment_id}/savepoints"
    );

    request.setStyledPathParam("deployment_id", deploymentId, "simple", false);
    request.setQueryParam("page", options?.page);
    request.setQueryParam("limit", options?.limit);
    return request.send(
      this.requestCtx,
      FlinkHfSavepointsPageSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/flink-deployments/{deployment_id}/savepoints`. */
  public createFlinkDeploymentSavepoint(
    deploymentId: string,
    triggerFlinkHfSavepointRequest: TriggerFlinkHfSavepointRequest,
    requestOptions?: RequestOptions
  ): APIPromise<FlinkHfSavepointResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/flink-deployments/{deployment_id}/savepoints"
    );

    request.setStyledPathParam("deployment_id", deploymentId, "simple", false);
    request.setBody(
      TriggerFlinkHfSavepointRequestSerializer.serialize(triggerFlinkHfSavepointRequest)
    );
    return request.send(
      this.requestCtx,
      FlinkHfSavepointResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/flink-savepoints/{savepoint_id}`. */
  public delete(savepointId: string, requestOptions?: RequestOptions): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/flink-savepoints/{savepoint_id}"
    );

    request.setStyledPathParam("savepoint_id", savepointId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
