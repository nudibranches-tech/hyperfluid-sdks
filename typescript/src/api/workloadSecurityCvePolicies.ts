// this file is @generated

import {
  type CveEnforcement,
  CveEnforcementSerializer,
} from "../models/cveEnforcement.js";
import {
  type OrgCvePolicyView,
  OrgCvePolicyViewSerializer,
} from "../models/orgCvePolicyView.js";
import { decodeList, decodePath } from "../decode.js";
import { WorkloadSecurityCvePoliciesRules } from "./workloadSecurityCvePoliciesRules.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `listEnforcements`. */
export interface WorkloadSecurityCvePoliciesListEnforcementsOptions {
  /** Only violations still open (default true). */
  includeReleased?: boolean | undefined;
}

/**
 * The workload security cve policies operations, reached through the client's `workloadSecurity.cvePolicies`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class WorkloadSecurityCvePolicies {
  private _rules?: WorkloadSecurityCvePoliciesRules;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The rules operations. */
  public get rules(): WorkloadSecurityCvePoliciesRules {
    this._rules ??= new WorkloadSecurityCvePoliciesRules(this.requestCtx);
    return this._rules;
  }

  /**
   * The CVE policy rules that apply to the organization: the platform's
   * (read-only) and its own.
   */
  public retrieve(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<OrgCvePolicyView> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/workload-security/cve-policies"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      OrgCvePolicyViewSerializer.parse,
      requestOptions
    );
  }

  /** The organization's CVE policy violations and what was done about them. */
  public listEnforcements(
    organizationId: string,
    options?: WorkloadSecurityCvePoliciesListEnforcementsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<CveEnforcement[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/workload-security/cve-policies/enforcements"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("include_released", options?.includeReleased);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          CveEnforcementSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }
}
