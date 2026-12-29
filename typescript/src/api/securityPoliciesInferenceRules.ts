// this file is @generated

import {
  type InferenceRulesView,
  InferenceRulesViewSerializer,
} from "../models/inferenceRulesView.js";
import {
  type SetInferenceRulesBody,
  SetInferenceRulesBodySerializer,
} from "../models/setInferenceRulesBody.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The security policies inference rules operations, reached through the client's `securityPolicies.inferenceRules`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class SecurityPoliciesInferenceRules {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * The organization's inference routing rules: the value in force of each, where it comes from,
   * whether the organization may set it, and the platform vocabulary a certification comes from.
   */
  public retrieve(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<InferenceRulesView> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/orgs/{organization_id}/security-policies/inference-rules"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      InferenceRulesViewSerializer.parse,
      requestOptions
    );
  }

  /**
   * Set the organization's inference routing rules. Requires `organization:set_inference_rules`.
   *
   * Only the fields sent change; they are written in dependency order (overflow to the federation
   * before overflow to external providers), and each change is recorded in the organization's
   * audit log as `SecurityRuleChanged`. A value equal to the one in force is not written.
   * Federation must be enabled on the installation; external overflow turns on only while
   * federation overflow is on after the save; a certification comes from the platform vocabulary,
   * and the certifications the platform requires of every organization stay.
   */
  public update(
    organizationId: string,
    setInferenceRulesBody: SetInferenceRulesBody,
    requestOptions?: RequestOptions
  ): APIPromise<InferenceRulesView> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/orgs/{organization_id}/security-policies/inference-rules"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(SetInferenceRulesBodySerializer.serialize(setInferenceRulesBody));
    return request.send(
      this.requestCtx,
      InferenceRulesViewSerializer.parse,
      requestOptions
    );
  }
}
