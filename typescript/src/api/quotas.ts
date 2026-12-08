// this file is @generated

import {
  type ListQuotaProfilesResponse,
  ListQuotaProfilesResponseSerializer,
} from "../models/listQuotaProfilesResponse.js";
import {
  type OrganizationQuotaResponse,
  OrganizationQuotaResponseSerializer,
} from "../models/organizationQuotaResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The quotas operations, reached through the client's `quotas`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class Quotas {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** Get quota overview for an organization (profile + current usage). */
  public list(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<OrganizationQuotaResponse> {
    const request = new HyperfluidRequest("GET", "/api/v1/orgs/{organization_id}/quotas");

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      OrganizationQuotaResponseSerializer.parse,
      requestOptions
    );
  }

  /** List all available quota profiles (plans). */
  public listQuotaProfiles(
    requestOptions?: RequestOptions
  ): APIPromise<ListQuotaProfilesResponse> {
    const request = new HyperfluidRequest("GET", "/api/v1/quota-profiles");

    return request.send(
      this.requestCtx,
      ListQuotaProfilesResponseSerializer.parse,
      requestOptions
    );
  }
}
