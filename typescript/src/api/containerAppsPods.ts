// this file is @generated

import {
  type ContainerAppPodInfo,
  ContainerAppPodInfoSerializer,
} from "../models/containerAppPodInfo.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";
import type { EventStream } from "../streaming.js";

/** The query and header parameters of `listLogs`. */
export interface ContainerAppsPodsListLogsOptions {
  /** Number of tail lines to start from (default: 100) */
  tailLines?: number | undefined;
  /** Read logs from the previous (last terminated) container instance so crash-loop output survives a restart (default: false) */
  previous?: boolean | undefined;
  /**
   * Container to read. Defaults to the pod's only/main container; name an
   * init container explicitly to tail its logs. 404 if the pod has no
   * container of that name.
   */
  container?: string | undefined;
}

/**
 * The container apps pods operations, reached through the client's `containerApps.pods`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class ContainerAppsPods {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/pods`. */
  public list(
    organizationId: string,
    appId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ContainerAppPodInfo[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/container-apps/{app_id}/pods"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("app_id", appId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          ContainerAppPodInfoSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/pods/{pod_name}/logs`. */
  public listLogs(
    organizationId: string,
    appId: string,
    podName: string,
    options?: ContainerAppsPodsListLogsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<EventStream> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/container-apps/{app_id}/pods/{pod_name}/logs"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("app_id", appId, "simple", false);
    request.setPathParam("pod_name", podName);
    request.setQueryParam("tail_lines", options?.tailLines);
    request.setQueryParam("previous", options?.previous);
    request.setQueryParam("container", options?.container);
    return request.sendEventStream(this.requestCtx, requestOptions);
  }
}
