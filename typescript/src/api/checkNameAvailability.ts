// this file is @generated

import {
  type CheckNameAvailabilityResponseData,
  CheckNameAvailabilityResponseDataSerializer,
} from "../models/checkNameAvailabilityResponseData.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The check name availability operations, reached through the client's `checkNameAvailability`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class CheckNameAvailability {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/harbors/{name}/available`. */
  public checkHarborNameAvailable(
    organizationId: string,
    name: string,
    requestOptions?: RequestOptions
  ): APIPromise<CheckNameAvailabilityResponseData> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{name}/available"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setPathParam("name", name);
    return request.send(
      this.requestCtx,
      CheckNameAvailabilityResponseDataSerializer.parse,
      requestOptions
    );
  }
}
