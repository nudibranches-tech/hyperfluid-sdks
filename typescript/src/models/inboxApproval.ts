// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type Approver, ApproverSerializer } from "./approver.js";
import { type GateItem, GateItemSerializer } from "./gateItem.js";
import { type VersionChanges, VersionChangesSerializer } from "./versionChanges.js";
import { type YggRuleCondition, YggRuleConditionSerializer } from "./yggRuleCondition.js";
/**
 * The approval a row asks of the caller: one rule the catalog's rules fire on a version in
 * review (or on a release, for its Production pin), at the version of the rule and on the subject
 * the approval binds to.
 */
export interface InboxApproval {
  approver: Approver;
  changes?: VersionChanges | null | undefined;
  condition: YggRuleCondition;
  /** What the version brings that made the rule fire (the models, the resources...). */
  items: string[];
  /**
   * The other approvals the same version needs, given separately, met or not. On an
   * `approve_version` row, the ones still missing only.
   */
  others: GateItem[];
  /** Why the rule asks, as the organization wrote it. */
  reason: string;
  ruleId: string;
  ruleVersion: number;
  /** What the approval binds to: send it back with the approval or the refusal. */
  subjectHash: string;
}

/** Converts `InboxApproval` values from (`parse`) and to (`serialize`) their JSON form. */
export const InboxApprovalSerializer = {
  parse(json: any, path = "$"): InboxApproval {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "approver",
        "changes",
        "condition",
        "items",
        "others",
        "reason",
        "rule_id",
        "rule_version",
        "subject_hash",
      ]),
      approver: ApproverSerializer.parse(json["approver"], decodePath(path, "approver")),
      changes:
        json["changes"] != null
          ? VersionChangesSerializer.parse(json["changes"], decodePath(path, "changes"))
          : json["changes"],
      condition: YggRuleConditionSerializer.parse(
        json["condition"],
        decodePath(path, "condition")
      ),
      items: decodeList(json["items"], path, "items", (item: any, p: string, i: number) =>
        decodeString(item, p, i)
      ),
      others: decodeList(
        json["others"],
        path,
        "others",
        (item: any, p: string, i: number) =>
          GateItemSerializer.parse(item, decodePath(p, i))
      ),
      reason: decodeString(json["reason"], path, "reason"),
      ruleId: decodeString(json["rule_id"], path, "rule_id"),
      ruleVersion: decodeInteger(json["rule_version"], path, "rule_version"),
      subjectHash: decodeString(json["subject_hash"], path, "subject_hash"),
    };
  },

  serialize(value: InboxApproval): any {
    return {
      ...extraProperties(value, [
        "approver",
        "changes",
        "condition",
        "items",
        "others",
        "reason",
        "ruleId",
        "ruleVersion",
        "subjectHash",
      ]),
      approver: ApproverSerializer.serialize(value.approver),
      changes:
        value.changes != null
          ? VersionChangesSerializer.serialize(value.changes)
          : value.changes,
      condition: YggRuleConditionSerializer.serialize(value.condition),
      items: value.items,
      others: value.others.map((item: any) => GateItemSerializer.serialize(item)),
      reason: value.reason,
      rule_id: value.ruleId,
      rule_version: value.ruleVersion,
      subject_hash: value.subjectHash,
    };
  },
};
