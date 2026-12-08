// this file is @generated

import {
  type CheckOrganizationNameAvailabilityResponseData,
  CheckOrganizationNameAvailabilityResponseDataSerializer,
} from "../models/checkOrganizationNameAvailabilityResponseData.js";
import {
  type CreateOrganizationRequestBody,
  CreateOrganizationRequestBodySerializer,
} from "../models/createOrganizationRequestBody.js";
import { type Org, OrgSerializer } from "../models/org.js";
import {
  type OrganizationOverviewResponse,
  OrganizationOverviewResponseSerializer,
} from "../models/organizationOverviewResponse.js";
import {
  type SetOrganizationLogsRetentionRequestBody,
  SetOrganizationLogsRetentionRequestBodySerializer,
} from "../models/setOrganizationLogsRetentionRequestBody.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `list`. */
export interface OrganizationsListOptions {
  name?: string | undefined;
  slug?: string | undefined;
  limit?: number | undefined;
  offset?: number | undefined;
}

/** The query and header parameters of `checkNameAvailability`. */
export interface OrganizationsCheckNameAvailabilityOptions {
  slug: string;
}

/**
 * The organizations operations, reached through the client's `organizations`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class Organizations {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations`. */
  public list(
    options?: OrganizationsListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<Org[]> {
    const request = new HyperfluidRequest("GET", "/api/v1/organizations");

    request.setQueryParam("name", options?.name);
    request.setQueryParam("slug", options?.slug);
    request.setQueryParam("limit", options?.limit);
    request.setQueryParam("offset", options?.offset);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          OrgSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/crd`. */
  public createCrd(
    createOrganizationRequestBody: CreateOrganizationRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest("POST", "/api/v1/organizations/crd");

    request.setBody(
      CreateOrganizationRequestBodySerializer.serialize(createOrganizationRequestBody)
    );
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `GET /api/v1/organizations/name-availability`. */
  public checkNameAvailability(
    options: OrganizationsCheckNameAvailabilityOptions,
    requestOptions?: RequestOptions
  ): APIPromise<CheckOrganizationNameAvailabilityResponseData> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/name-availability"
    );

    request.setQueryParam("slug", options.slug);
    return request.send(
      this.requestCtx,
      CheckOrganizationNameAvailabilityResponseDataSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}`. */
  public retrieve(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<Org> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(this.requestCtx, OrgSerializer.parse, requestOptions);
  }

  /** `DELETE /api/v1/organizations/{organization_id}/crd`. */
  public deleteCrd(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/crd"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /**
   * Set (or clear) the org's per-org logs retention (ADR-0020).
   *
   * This is a query-time visibility clamp: the console never surfaces logs older
   * than `logs_retention_days` to the org's members. Disk retention stays global
   * (30d) — VictoriaLogs OSS has no per-tenant disk retention. `null` clears the
   * clamp; a value must be within `1..=30`.
   *
   * Gated by `Permission::OrganizationUpdate` ("Change organization settings") —
   * the same permission any org-settings mutation requires — plus the org
   * member guard, mirroring the org detail route's scope.
   */
  public updateLogsRetention(
    organizationId: string,
    setOrganizationLogsRetentionRequestBody: SetOrganizationLogsRetentionRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<Org> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/organizations/{organization_id}/logs-retention"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(
      SetOrganizationLogsRetentionRequestBodySerializer.serialize(
        setOrganizationLogsRetentionRequestBody
      )
    );
    return request.send(this.requestCtx, OrgSerializer.parse, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/overview`. */
  public retrieveOverview(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<OrganizationOverviewResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/overview"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      OrganizationOverviewResponseSerializer.parse,
      requestOptions
    );
  }
}
