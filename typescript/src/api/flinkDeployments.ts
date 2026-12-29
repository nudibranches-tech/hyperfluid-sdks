// this file is @generated

import {
  type CreateFlinkHfDeploymentRequest,
  CreateFlinkHfDeploymentRequestSerializer,
} from "../models/createFlinkHfDeploymentRequest.js";
import {
  type FlinkDeploymentActionRequest,
  FlinkDeploymentActionRequestSerializer,
} from "../models/flinkDeploymentActionRequest.js";
import {
  type FlinkHfDeploymentResponse,
  FlinkHfDeploymentResponseSerializer,
} from "../models/flinkHfDeploymentResponse.js";
import {
  type FlinkHfDeploymentsPage,
  FlinkHfDeploymentsPageSerializer,
} from "../models/flinkHfDeploymentsPage.js";
import {
  type UpdateFlinkHfDeploymentRequest,
  UpdateFlinkHfDeploymentRequestSerializer,
} from "../models/updateFlinkHfDeploymentRequest.js";
import type { APIPromise } from "../apiPromise.js";
import { PagePromise } from "../pagination.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `list`. */
export interface FlinkDeploymentsListOptions {
  page?: number | undefined;
  limit?: number | undefined;
  search?: string | undefined;
}

/**
 * The flink deployments operations, reached through the client's `flinkDeployments`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class FlinkDeployments {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/flink-deployments/{deployment_id}`. */
  public retrieve(
    deploymentId: string,
    requestOptions?: RequestOptions
  ): APIPromise<FlinkHfDeploymentResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/flink-deployments/{deployment_id}"
    );

    request.setStyledPathParam("deployment_id", deploymentId, "simple", false);
    return request.send(
      this.requestCtx,
      FlinkHfDeploymentResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/flink-deployments/{deployment_id}`. */
  public delete(deploymentId: string, requestOptions?: RequestOptions): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/flink-deployments/{deployment_id}"
    );

    request.setStyledPathParam("deployment_id", deploymentId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `PATCH /api/v1/flink-deployments/{deployment_id}`. */
  public update(
    deploymentId: string,
    updateFlinkHfDeploymentRequest: UpdateFlinkHfDeploymentRequest,
    requestOptions?: RequestOptions
  ): APIPromise<FlinkHfDeploymentResponse> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/flink-deployments/{deployment_id}"
    );

    request.setStyledPathParam("deployment_id", deploymentId, "simple", false);
    request.setBody(
      UpdateFlinkHfDeploymentRequestSerializer.serialize(updateFlinkHfDeploymentRequest)
    );
    return request.send(
      this.requestCtx,
      FlinkHfDeploymentResponseSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/flink-deployments/{deployment_id}/actions`. */
  public createAction(
    deploymentId: string,
    flinkDeploymentActionRequest: FlinkDeploymentActionRequest,
    requestOptions?: RequestOptions
  ): APIPromise<FlinkHfDeploymentResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/flink-deployments/{deployment_id}/actions"
    );

    request.setStyledPathParam("deployment_id", deploymentId, "simple", false);
    request.setBody(
      FlinkDeploymentActionRequestSerializer.serialize(flinkDeploymentActionRequest)
    );
    return request.send(
      this.requestCtx,
      FlinkHfDeploymentResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * `GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-deployments`.
   *
   * Await it for the first page: the response body, its properties read on the page, with
   * `items`, `hasNextPage()`, `getNextPage()` and `iterPages()`. Or iterate it with `for await`
   * over every item of every page, fetched on demand.
   */
  public list(
    orgId: string,
    harborId: string,
    options?: FlinkDeploymentsListOptions,
    requestOptions?: RequestOptions
  ): PagePromise<FlinkHfDeploymentsPage, FlinkHfDeploymentResponse> {
    return new PagePromise<FlinkHfDeploymentsPage, FlinkHfDeploymentResponse>(
      {
        style: "page",
        items: (page) => page.data,
        firstPage: 0,
        fetch: (page) =>
          this.#list(orgId, harborId, { ...options, page: page }, requestOptions),
      },
      options?.page
    );
  }

  #list(
    orgId: string,
    harborId: string,
    options?: FlinkDeploymentsListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<FlinkHfDeploymentsPage> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-deployments"
    );

    request.setStyledPathParam("org_id", orgId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setQueryParam("page", options?.page);
    request.setQueryParam("limit", options?.limit);
    request.setQueryParam("search", options?.search);
    return request.send(
      this.requestCtx,
      FlinkHfDeploymentsPageSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-deployments`. */
  public create(
    orgId: string,
    harborId: string,
    createFlinkHfDeploymentRequest: CreateFlinkHfDeploymentRequest,
    requestOptions?: RequestOptions
  ): APIPromise<FlinkHfDeploymentResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-deployments"
    );

    request.setStyledPathParam("org_id", orgId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(
      CreateFlinkHfDeploymentRequestSerializer.serialize(createFlinkHfDeploymentRequest)
    );
    return request.send(
      this.requestCtx,
      FlinkHfDeploymentResponseSerializer.parse,
      requestOptions
    );
  }
}
