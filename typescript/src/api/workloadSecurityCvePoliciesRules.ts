// this file is @generated

import { type CveRule, CveRuleSerializer } from "../models/cveRule.js";
import { type CveRuleInput, CveRuleInputSerializer } from "../models/cveRuleInput.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The workload security cve policies rules operations, reached through the client's `workloadSecurity.cvePolicies.rules`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class WorkloadSecurityCvePoliciesRules {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * Add an organization rule. It applies on top of the platform's: an
   * organization can tighten its posture, never loosen it.
   */
  public create(
    organizationId: string,
    cveRuleInput: CveRuleInput,
    requestOptions?: RequestOptions
  ): APIPromise<CveRule> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/workload-security/cve-policies/rules"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(CveRuleInputSerializer.serialize(cveRuleInput));
    return request.send(this.requestCtx, CveRuleSerializer.parse, requestOptions);
  }

  /** `PUT /api/v1/organizations/{organization_id}/workload-security/cve-policies/rules/{rule_id}`. */
  public update(
    organizationId: string,
    ruleId: string,
    cveRuleInput: CveRuleInput,
    requestOptions?: RequestOptions
  ): APIPromise<CveRule> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/workload-security/cve-policies/rules/{rule_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("rule_id", ruleId, "simple", false);
    request.setBody(CveRuleInputSerializer.serialize(cveRuleInput));
    return request.send(this.requestCtx, CveRuleSerializer.parse, requestOptions);
  }

  /** `DELETE /api/v1/organizations/{organization_id}/workload-security/cve-policies/rules/{rule_id}`. */
  public delete(
    organizationId: string,
    ruleId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/workload-security/cve-policies/rules/{rule_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("rule_id", ruleId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
