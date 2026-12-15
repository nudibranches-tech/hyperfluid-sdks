// this file is @generated

import {
  type EvaluateRulesRequest,
  EvaluateRulesRequestSerializer,
} from "../models/evaluateRulesRequest.js";
import { type RuleDraft, RuleDraftSerializer } from "../models/ruleDraft.js";
import {
  type RuleHistoryEntry,
  RuleHistoryEntrySerializer,
} from "../models/ruleHistoryEntry.js";
import {
  type RulesEvaluation,
  RulesEvaluationSerializer,
} from "../models/rulesEvaluation.js";
import {
  type UpdateRuleRequest,
  UpdateRuleRequestSerializer,
} from "../models/updateRuleRequest.js";
import {
  type YggApprovalRule,
  YggApprovalRuleSerializer,
} from "../models/yggApprovalRule.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The yggdrasil approval rules operations, reached through the client's `yggdrasil.approvalRules`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class YggdrasilApprovalRules {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * The catalog's approval rules in the order they are evaluated. The first read of a catalog writes
   * its default rules (those of its preset).
   */
  public list(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<YggApprovalRule[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/approval-rules"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          YggApprovalRuleSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** Add an approval rule to the catalog. Only a holder of `GroupUpdate` does, as for the settings. */
  public create(
    organizationId: string,
    harborId: string,
    ruleDraft: RuleDraft,
    requestOptions?: RequestOptions
  ): APIPromise<YggApprovalRule> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/approval-rules"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(RuleDraftSerializer.serialize(ruleDraft));
    return request.send(this.requestCtx, YggApprovalRuleSerializer.parse, requestOptions);
  }

  /**
   * The approvals a version needs under the catalog's rules, with their reasons: a drafted Spec (a
   * version card of the creation flow) or a Change, against the version its product's Production
   * runs. `needed` empty: no approval needed. A read: nothing is written but a catalog's default
   * rules on its first read.
   */
  public evaluate(
    organizationId: string,
    harborId: string,
    evaluateRulesRequest: EvaluateRulesRequest,
    requestOptions?: RequestOptions
  ): APIPromise<RulesEvaluation> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/approval-rules/evaluate"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(EvaluateRulesRequestSerializer.serialize(evaluateRulesRequest));
    return request.send(this.requestCtx, RulesEvaluationSerializer.parse, requestOptions);
  }

  /** Who changed which approval rule, when, and from what: newest first, the last 200 changes. */
  public listHistory(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<RuleHistoryEntry[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/approval-rules/history"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          RuleHistoryEntrySerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /**
   * Replace an approval rule, as the caller saw it at `version`. A save that changes nothing keeps
   * the version.
   */
  public update(
    organizationId: string,
    harborId: string,
    ruleId: string,
    updateRuleRequest: UpdateRuleRequest,
    requestOptions?: RequestOptions
  ): APIPromise<YggApprovalRule> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/approval-rules/{rule_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("rule_id", ruleId, "simple", false);
    request.setBody(UpdateRuleRequestSerializer.serialize(updateRuleRequest));
    return request.send(this.requestCtx, YggApprovalRuleSerializer.parse, requestOptions);
  }

  /** Delete an approval rule; its history stays. */
  public delete(
    organizationId: string,
    harborId: string,
    ruleId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/approval-rules/{rule_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("rule_id", ruleId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
