// this file is @generated

import {
  type FlinkCheckpointsResponse,
  FlinkCheckpointsResponseSerializer,
} from "../models/flinkCheckpointsResponse.js";
import { type FlinkJobGraph, FlinkJobGraphSerializer } from "../models/flinkJobGraph.js";
import {
  type FlinkJobResponse,
  FlinkJobResponseSerializer,
} from "../models/flinkJobResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The flink jobs operations, reached through the client's `flinkJobs`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class FlinkJobs {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/flink-deployments/{deployment_id}/job`. */
  public retrieveFlinkDeploymentJob(
    deploymentId: string,
    requestOptions?: RequestOptions
  ): APIPromise<FlinkJobResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/flink-deployments/{deployment_id}/job"
    );

    request.setStyledPathParam("deployment_id", deploymentId, "simple", false);
    return request.send(
      this.requestCtx,
      FlinkJobResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/flink-deployments/{deployment_id}/job/checkpoints`. */
  public listFlinkDeploymentJobCheckpoints(
    deploymentId: string,
    requestOptions?: RequestOptions
  ): APIPromise<FlinkCheckpointsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/flink-deployments/{deployment_id}/job/checkpoints"
    );

    request.setStyledPathParam("deployment_id", deploymentId, "simple", false);
    return request.send(
      this.requestCtx,
      FlinkCheckpointsResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/flink-deployments/{deployment_id}/job/graph`. */
  public retrieveFlinkDeploymentJobGraph(
    deploymentId: string,
    requestOptions?: RequestOptions
  ): APIPromise<FlinkJobGraph> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/flink-deployments/{deployment_id}/job/graph"
    );

    request.setStyledPathParam("deployment_id", deploymentId, "simple", false);
    return request.send(this.requestCtx, FlinkJobGraphSerializer.parse, requestOptions);
  }
}
