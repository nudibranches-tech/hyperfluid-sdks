// this file is @generated

import {
  type ContainerAppsUsageResponse,
  ContainerAppsUsageResponseSerializer,
} from "../models/containerAppsUsageResponse.js";
import type { MetricsRange } from "../models/metricsRange.js";
import { MonitoringHarborsGithubRunners } from "./monitoringHarborsGithubRunners.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `retrieveContainerAppsUsage`. */
export interface MonitoringHarborsRetrieveContainerAppsUsageOptions {
  range?: MetricsRange | undefined;
}

/** The monitoring harbors operations, reached through the client's `monitoring.harbors`. */
export class MonitoringHarbors {
  private _githubRunners?: MonitoringHarborsGithubRunners;
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The github runners operations. */
  public get githubRunners(): MonitoringHarborsGithubRunners {
    this._githubRunners ??= new MonitoringHarborsGithubRunners(this.requestCtx);
    return this._githubRunners;
  }

  /** Resource usage of every container app of an environment. */
  public retrieveContainerAppsUsage(
    organizationId: string,
    harborId: string,
    options?: MonitoringHarborsRetrieveContainerAppsUsageOptions,
    requestOptions?: RequestOptions
  ): APIPromise<ContainerAppsUsageResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/monitoring/harbors/{harbor_id}/container-apps/usage"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setQueryParam("range", options?.range);
    return request.send(
      this.requestCtx,
      ContainerAppsUsageResponseSerializer.parse,
      requestOptions
    );
  }
}
