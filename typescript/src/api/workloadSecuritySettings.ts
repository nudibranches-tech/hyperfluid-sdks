// this file is @generated

import {
  type OrgWorkloadScanSettingsResponse,
  OrgWorkloadScanSettingsResponseSerializer,
} from "../models/orgWorkloadScanSettingsResponse.js";
import {
  type SetOrgSettingsBody,
  SetOrgSettingsBodySerializer,
} from "../models/setOrgSettingsBody.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The workload security settings operations, reached through the client's `workloadSecurity.settings`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class WorkloadSecuritySettings {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/workload-security/settings`. */
  public list(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<OrgWorkloadScanSettingsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/workload-security/settings"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      OrgWorkloadScanSettingsResponseSerializer.parse,
      requestOptions
    );
  }

  /** `PUT /api/v1/organizations/{organization_id}/workload-security/settings`. */
  public update(
    organizationId: string,
    setOrgSettingsBody: SetOrgSettingsBody,
    requestOptions?: RequestOptions
  ): APIPromise<OrgWorkloadScanSettingsResponse> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/workload-security/settings"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(SetOrgSettingsBodySerializer.serialize(setOrgSettingsBody));
    return request.send(
      this.requestCtx,
      OrgWorkloadScanSettingsResponseSerializer.parse,
      requestOptions
    );
  }
}
