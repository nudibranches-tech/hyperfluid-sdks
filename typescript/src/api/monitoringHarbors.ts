// this file is @generated

import {
  type ContainerAppsUsageResponse,
  ContainerAppsUsageResponseSerializer,
} from "../models/containerAppsUsageResponse.js";
import type { MetricsRange } from "../models/metricsRange.js";
import {
  type VirtualMachinesUsageResponse,
  VirtualMachinesUsageResponseSerializer,
} from "../models/virtualMachinesUsageResponse.js";
import {
  type VolumesUsageResponse,
  VolumesUsageResponseSerializer,
} from "../models/volumesUsageResponse.js";
import { MonitoringHarborsGithubRunners } from "./monitoringHarborsGithubRunners.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `retrieveContainerAppsUsage`. */
export interface MonitoringHarborsRetrieveContainerAppsUsageOptions {
  /** Trailing window ending now (default `1h`). Not combined with `from`/`to`. */
  range?: MetricsRange | undefined;
  /** Start of an explicit window, RFC 3339. Given with `to`. */
  from?: Date | undefined;
  /**
   * End of an explicit window, RFC 3339, after `from`. The window is fitted
   * (read up to now, its newest 30 days, at least one step) and echoed.
   */
  to?: Date | undefined;
}

/** The query and header parameters of `retrieveVirtualMachinesUsage`. */
export interface MonitoringHarborsRetrieveVirtualMachinesUsageOptions {
  /** Trailing window ending now (default `1h`). Not combined with `from`/`to`. */
  range?: MetricsRange | undefined;
  /** Start of an explicit window, RFC 3339. Given with `to`. */
  from?: Date | undefined;
  /**
   * End of an explicit window, RFC 3339, after `from`. The window is fitted
   * (read up to now, its newest 30 days, at least one step) and echoed.
   */
  to?: Date | undefined;
}

/**
 * The monitoring harbors operations, reached through the client's `monitoring.harbors`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class MonitoringHarbors {
  private _githubRunners?: MonitoringHarborsGithubRunners;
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
    request.setQueryParam("from", options?.from);
    request.setQueryParam("to", options?.to);
    return request.send(
      this.requestCtx,
      ContainerAppsUsageResponseSerializer.parse,
      requestOptions
    );
  }

  /** CPU and memory of every virtual machine of an environment. */
  public retrieveVirtualMachinesUsage(
    organizationId: string,
    harborId: string,
    options?: MonitoringHarborsRetrieveVirtualMachinesUsageOptions,
    requestOptions?: RequestOptions
  ): APIPromise<VirtualMachinesUsageResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/monitoring/harbors/{harbor_id}/virtual-machines/usage"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setQueryParam("range", options?.range);
    request.setQueryParam("from", options?.from);
    request.setQueryParam("to", options?.to);
    return request.send(
      this.requestCtx,
      VirtualMachinesUsageResponseSerializer.parse,
      requestOptions
    );
  }

  /** Current fill of every volume of an environment. */
  public retrieveVolumesUsage(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<VolumesUsageResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/monitoring/harbors/{harbor_id}/volumes/usage"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      VolumesUsageResponseSerializer.parse,
      requestOptions
    );
  }
}
