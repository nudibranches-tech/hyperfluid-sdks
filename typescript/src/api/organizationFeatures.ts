// this file is @generated

import {
  type OrgFeaturesResponse,
  OrgFeaturesResponseSerializer,
} from "../models/orgFeaturesResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The organization features operations, reached through the client's `organizationFeatures`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class OrganizationFeatures {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** Effective feature flags for the organization. */
  public listOrgFeatures(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<OrgFeaturesResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/orgs/{organization_id}/features"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      OrgFeaturesResponseSerializer.parse,
      requestOptions
    );
  }
}
