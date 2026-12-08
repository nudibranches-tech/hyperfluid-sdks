// this file is @generated

import {
  type ApplyApprovalPresetResponse,
  ApplyApprovalPresetResponseSerializer,
} from "../models/applyApprovalPresetResponse.js";
import {
  type ApprovalRuleHistoryEntry,
  ApprovalRuleHistoryEntrySerializer,
} from "../models/approvalRuleHistoryEntry.js";
import {
  type ApprovalRulesResponse,
  ApprovalRulesResponseSerializer,
} from "../models/approvalRulesResponse.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The access requests approval rules operations, reached through the client's `accessRequests.approvalRules`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class AccessRequestsApprovalRules {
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
   * The applied changes of the organization's approval rules, newest first.
   *
   * Each entry says the rule, its count before and after, when it was applied
   * and how many approvals the change carried. Who asked and who approved are
   * named, without an address, only for a caller who holds `organization:update`
   * or `request:audit`; for anyone else those fields are absent. A service
   * account is refused.
   */
  public listHistory(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<ApprovalRuleHistoryEntry[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/approval-rules/history"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          ApprovalRuleHistoryEntrySerializer.parse(item, decodePath(p, i))
        ),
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
