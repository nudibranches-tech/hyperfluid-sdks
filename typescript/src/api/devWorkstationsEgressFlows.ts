// this file is @generated

import {
  type DevWorkstationEgressFlowsResponse,
  DevWorkstationEgressFlowsResponseSerializer,
} from "../models/devWorkstationEgressFlowsResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `listDevWorkstationEgressFlows`. */
export interface DevWorkstationsEgressFlowsListDevWorkstationEgressFlowsOptions {
  /**
   * Lookback window in seconds. Default 900 (15 min), clamped to
   * [`MAX_SINCE_SECS`].
   */
  sinceSecs?: number | undefined;
  /** `all` (default) | `forwarded` | `dropped`. Any other value is a 400. */
  verdict?: string | undefined;
}

/**
 * The dev workstations egress flows operations, reached through the client's `devWorkstationsEgressFlows`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class DevWorkstationsEgressFlows {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/dev/workstations/{id}/egress/flows`. */
  public listDevWorkstationEgressFlows(
    id: string,
    options?: DevWorkstationsEgressFlowsListDevWorkstationEgressFlowsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<DevWorkstationEgressFlowsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/dev/workstations/{id}/egress/flows"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setQueryParam("since_secs", options?.sinceSecs);
    request.setQueryParam("verdict", options?.verdict);
    return request.send(
      this.requestCtx,
      DevWorkstationEgressFlowsResponseSerializer.parse,
      requestOptions
    );
  }
}
