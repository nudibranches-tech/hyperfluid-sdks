// this file is @generated

import {
  type ApplyApprovalPresetResponse,
  ApplyApprovalPresetResponseSerializer,
} from "../models/applyApprovalPresetResponse.js";
import {
  type ApprovalRulesResponse,
  ApprovalRulesResponseSerializer,
} from "../models/approvalRulesResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The access requests approval rules operations, reached through the client's `accessRequests.approvalRules`. */
export class AccessRequestsApprovalRules {
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * How many approvers each kind of request needs in this organization.
   *
   * A rule never set reads as the built-in count of 1 with `is_default` set.
   */
  public list(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ApprovalRulesResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/approval-rules"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      ApprovalRulesResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Proposes the recommended approval preset: one `approval_rule_change` request
   * per rule whose count differs. Each is decided like any other request.
   */
  public preset(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ApplyApprovalPresetResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/approval-rules/preset"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      ApplyApprovalPresetResponseSerializer.parse,
      requestOptions
    );
  }
}
