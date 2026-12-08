// this file is @generated

import {
  type AirflowPodResponse,
  AirflowPodResponseSerializer,
} from "../models/airflowPodResponse.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";
import type { EventStream } from "../streaming.js";

/** The query and header parameters of `listLogs`. */
export interface AirflowsPodsListLogsOptions {
  /** Number of tail lines to start from (default: 100) */
  tailLines?: number | undefined;
  /** Read logs from the previous (last terminated) container instance so crash-loop output survives a restart (default: false) */
  previous?: boolean | undefined;
  /** Container to read. Defaults to the component's own container (`airflow-scheduler` and friends, `base` on a task pod); name one explicitly to read a component pod's `dag-sync` sidecar or an init container. */
  container?: string | undefined;
}

/**
 * The airflows pods operations, reached through the client's `airflows.pods`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class AirflowsPods {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/pods`. */
  public list(
    organizationId: string,
    instanceId: string,
    requestOptions?: RequestOptions
  ): APIPromise<AirflowPodResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/airflows/{instance_id}/pods"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          AirflowPodResponseSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/pods/{pod_name}/logs`. */
  public listLogs(
    organizationId: string,
    instanceId: string,
    podName: string,
    options?: AirflowsPodsListLogsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<EventStream> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/airflows/{instance_id}/pods/{pod_name}/logs"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("instance_id", instanceId, "simple", false);
    request.setPathParam("pod_name", podName);
    request.setQueryParam("tail_lines", options?.tailLines);
    request.setQueryParam("previous", options?.previous);
    request.setQueryParam("container", options?.container);
    return request.sendEventStream(this.requestCtx, requestOptions);
  }
}
