// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type ApprovalRuleKey, ApprovalRuleKeySerializer } from "./approvalRuleKey.js";
import { type ApproverGroup, ApproverGroupSerializer } from "./approverGroup.js";
import { type PersonRef, PersonRefSerializer } from "./personRef.js";
import { type PreviewOutcome, PreviewOutcomeSerializer } from "./previewOutcome.js";
import { type RiskTag, RiskTagSerializer } from "./riskTag.js";
/** What opening a request would do, without opening it. */
export interface AccessRequestPreview {
  /**
   * The keys you already hold for the scope and the length asked. Absent on
   * an environment you cannot read.
   */
  alreadyHeld?: string[] | null | undefined;
  approverGroup?: (ApproverGroup | (string & {})) | null | undefined;
  /**
   * Who would decide it, by name: only for ordinary access on an
   * environment (or the whole organization) you can read, when the
   * organization lets it. Never an address.
   */
  approverNames?: PersonRef[] | null | undefined;
  /**
   * Members other than you who could approve it: 0, 1, 2, or 3 for "3 or
   * more". Counted at the chip duration (1, 8, 24, 168 or 720 hours) at or
   * above the one asked. Absent on an environment you cannot read.
   */
  eligibleApprovers?: number | null | undefined;
  /**
   * When the access would end, for a request with a duration. Absent on an
   * environment you cannot read.
   */
  grantEndsAt?: Date | null | undefined;
  /** The permission keys the request would confer. */
  keys: string[];
  /**
   * Your own open request that an `already_open` or `different_open`
   * outcome points at.
   */
  openRequestId?: string | null | undefined;
  outcome: PreviewOutcome | (string & {});
  /**
   * The machine-readable reason, for `refused` and for the outcomes that
   * stand for an error of `create`.
   */
  refusalCode?: string | null | undefined;
  /** Approvers the request would need. */
  requiredApprovals: number;
  ruleKey: ApprovalRuleKey | (string & {});
  /** Why the request counts as sensitive: the risks of the keys it asks for. */
  sensitiveReasons: (RiskTag | (string & {}))[];
}

/** Converts `AccessRequestPreview` values from (`parse`) and to (`serialize`) their JSON form. */
export const AccessRequestPreviewSerializer = {
  parse(json: any, path = "$"): AccessRequestPreview {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "already_held",
        "approver_group",
        "approver_names",
        "eligible_approvers",
        "grant_ends_at",
        "keys",
        "open_request_id",
        "outcome",
        "refusal_code",
        "required_approvals",
        "rule_key",
        "sensitive_reasons",
      ]),
      alreadyHeld:
        json["already_held"] != null
          ? decodeList(
              json["already_held"],
              path,
              "already_held",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : json["already_held"],
      approverGroup:
        json["approver_group"] != null
          ? ApproverGroupSerializer.parse(
              json["approver_group"],
              decodePath(path, "approver_group")
            )
          : json["approver_group"],
      approverNames:
        json["approver_names"] != null
          ? decodeList(
              json["approver_names"],
              path,
              "approver_names",
              (item: any, p: string, i: number) =>
                PersonRefSerializer.parse(item, decodePath(p, i))
            )
          : json["approver_names"],
      eligibleApprovers:
        json["eligible_approvers"] != null
          ? decodeInteger(json["eligible_approvers"], path, "eligible_approvers")
          : json["eligible_approvers"],
      grantEndsAt:
        json["grant_ends_at"] != null
          ? decodeDateTime(json["grant_ends_at"], path, "grant_ends_at")
          : json["grant_ends_at"],
      keys: decodeList(json["keys"], path, "keys", (item: any, p: string, i: number) =>
        decodeString(item, p, i)
      ),
      openRequestId:
        json["open_request_id"] != null
          ? decodeString(json["open_request_id"], path, "open_request_id")
          : json["open_request_id"],
      outcome: PreviewOutcomeSerializer.parse(
        json["outcome"],
        decodePath(path, "outcome")
      ),
      refusalCode:
        json["refusal_code"] != null
          ? decodeString(json["refusal_code"], path, "refusal_code")
          : json["refusal_code"],
      requiredApprovals: decodeInteger(
        json["required_approvals"],
        path,
        "required_approvals"
      ),
      ruleKey: ApprovalRuleKeySerializer.parse(
        json["rule_key"],
        decodePath(path, "rule_key")
      ),
      sensitiveReasons: decodeList(
        json["sensitive_reasons"],
        path,
        "sensitive_reasons",
        (item: any, p: string, i: number) =>
          RiskTagSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: AccessRequestPreview): any {
    return {
      ...extraProperties(value, [
        "alreadyHeld",
        "approverGroup",
        "approverNames",
        "eligibleApprovers",
        "grantEndsAt",
        "keys",
        "openRequestId",
        "outcome",
        "refusalCode",
        "requiredApprovals",
        "ruleKey",
        "sensitiveReasons",
      ]),
      already_held: value.alreadyHeld,
      approver_group:
        value.approverGroup != null
          ? ApproverGroupSerializer.serialize(value.approverGroup)
          : value.approverGroup,
      approver_names:
        value.approverNames != null
          ? value.approverNames.map((item: any) => PersonRefSerializer.serialize(item))
          : value.approverNames,
      eligible_approvers: value.eligibleApprovers,
      grant_ends_at: value.grantEndsAt,
      keys: value.keys,
      open_request_id: value.openRequestId,
      outcome: PreviewOutcomeSerializer.serialize(value.outcome),
      refusal_code: value.refusalCode,
      required_approvals: value.requiredApprovals,
      rule_key: ApprovalRuleKeySerializer.serialize(value.ruleKey),
      sensitive_reasons: value.sensitiveReasons.map((item: any) =>
        RiskTagSerializer.serialize(item)
      ),
    };
  },
};
