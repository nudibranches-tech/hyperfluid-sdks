// this file is @generated

import {
  type DevWorkstationMetrics,
  DevWorkstationMetricsSerializer,
} from "../models/devWorkstationMetrics.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The dev workstations metrics operations, reached through the client's `devWorkstationsMetrics`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class DevWorkstationsMetrics {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/dev/workstations/{id}/metrics`. */
  public listDevWorkstationMetrics(
    id: string,
    requestOptions?: RequestOptions
  ): APIPromise<DevWorkstationMetrics> {
    const request = new HyperfluidRequest("GET", "/api/dev/workstations/{id}/metrics");

    request.setStyledPathParam("id", id, "simple", false);
    return request.send(
      this.requestCtx,
      DevWorkstationMetricsSerializer.parse,
      requestOptions
    );
  }
}
