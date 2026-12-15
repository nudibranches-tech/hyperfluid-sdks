// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeObject,
  decodeString,
} from "../decode.js";
/** A rule approval given on a Change (slice S7): the rule at its version, on the version's subject. */
export interface YggApprovalView {
  approvedAt: Date;
  approverId: string;
  approverName: string;
  /**
   * The rule is still at that version, the subject is the version's current one, and the
   * approver is still who the rule names; otherwise the approval is void.
   */
  counts: boolean;
  /** Why the rule asks, while the Change still needs it. */
  reason?: string | null | undefined;
  ruleId: string;
  ruleVersion: number;
  subjectHash: string;
}

/** Converts `YggApprovalView` values from (`parse`) and to (`serialize`) their JSON form. */
export const YggApprovalViewSerializer = {
  parse(json: any, path = "$"): YggApprovalView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "approved_at",
        "approver_id",
        "approver_name",
        "counts",
        "reason",
        "rule_id",
        "rule_version",
        "subject_hash",
      ]),
      approvedAt: decodeDateTime(json["approved_at"], path, "approved_at"),
      approverId: decodeString(json["approver_id"], path, "approver_id"),
      approverName: decodeString(json["approver_name"], path, "approver_name"),
      counts: decodeBoolean(json["counts"], path, "counts"),
      reason:
        json["reason"] != null
          ? decodeString(json["reason"], path, "reason")
          : json["reason"],
      ruleId: decodeString(json["rule_id"], path, "rule_id"),
      ruleVersion: decodeInteger(json["rule_version"], path, "rule_version"),
      subjectHash: decodeString(json["subject_hash"], path, "subject_hash"),
    };
  },

  serialize(value: YggApprovalView): any {
    return {
      ...extraProperties(value, [
        "approvedAt",
        "approverId",
        "approverName",
        "counts",
        "reason",
        "ruleId",
        "ruleVersion",
        "subjectHash",
      ]),
      approved_at: value.approvedAt,
      approver_id: value.approverId,
      approver_name: value.approverName,
      counts: value.counts,
      reason: value.reason,
      rule_id: value.ruleId,
      rule_version: value.ruleVersion,
      subject_hash: value.subjectHash,
    };
  },
};
