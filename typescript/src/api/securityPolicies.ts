// this file is @generated

import {
  type OrgSecurityPoliciesResponse,
  OrgSecurityPoliciesResponseSerializer,
} from "../models/orgSecurityPoliciesResponse.js";
import { SecurityPoliciesInferenceRules } from "./securityPoliciesInferenceRules.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The security policies operations, reached through the client's `securityPolicies`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class SecurityPolicies {
  private _inferenceRules?: SecurityPoliciesInferenceRules;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The inference rules operations. */
  public get inferenceRules(): SecurityPoliciesInferenceRules {
    this._inferenceRules ??= new SecurityPoliciesInferenceRules(this.requestCtx);
    return this._inferenceRules;
  }

  /** Effective security policies for the organization. */
  public list(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<OrgSecurityPoliciesResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/orgs/{organization_id}/security-policies"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      OrgSecurityPoliciesResponseSerializer.parse,
      requestOptions
    );
  }
}
