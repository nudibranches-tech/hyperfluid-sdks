// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
} from "../decode.js";
import { type ApprovalRuleKey, ApprovalRuleKeySerializer } from "./approvalRuleKey.js";
import { type PersonName, PersonNameSerializer } from "./personName.js";
/** One applied change of an approval rule. */
export interface ApprovalRuleHistoryEntry {
  appliedAt: Date;
  /** Approvals the change carried. */
  approvals: number;
  /** Who approved; same rule. */
  approvers?: PersonName[] | null | undefined;
  /** The count before; absent when it was not recorded. */
  from?: number | null | undefined;
  requester?: PersonName | null | undefined;
  ruleKey: ApprovalRuleKey | (string & {});
  to: number;
}

/** Converts `ApprovalRuleHistoryEntry` values from (`parse`) and to (`serialize`) their JSON form. */
export const ApprovalRuleHistoryEntrySerializer = {
  parse(json: any, path = "$"): ApprovalRuleHistoryEntry {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "applied_at",
        "approvals",
        "approvers",
        "from",
        "requester",
        "rule_key",
        "to",
      ]),
      appliedAt: decodeDateTime(json["applied_at"], path, "applied_at"),
      approvals: decodeInteger(json["approvals"], path, "approvals"),
      approvers:
        json["approvers"] != null
          ? decodeList(
              json["approvers"],
              path,
              "approvers",
              (item: any, p: string, i: number) =>
                PersonNameSerializer.parse(item, decodePath(p, i))
            )
          : json["approvers"],
      from:
        json["from"] != null ? decodeInteger(json["from"], path, "from") : json["from"],
      requester:
        json["requester"] != null
          ? PersonNameSerializer.parse(json["requester"], decodePath(path, "requester"))
          : json["requester"],
      ruleKey: ApprovalRuleKeySerializer.parse(
        json["rule_key"],
        decodePath(path, "rule_key")
      ),
      to: decodeInteger(json["to"], path, "to"),
    };
  },

  serialize(value: ApprovalRuleHistoryEntry): any {
    return {
      ...extraProperties(value, [
        "appliedAt",
        "approvals",
        "approvers",
        "from",
        "requester",
        "ruleKey",
        "to",
      ]),
      applied_at: value.appliedAt,
      approvals: value.approvals,
      approvers:
        value.approvers != null
          ? value.approvers.map((item: any) => PersonNameSerializer.serialize(item))
          : value.approvers,
      from: value.from,
      requester:
        value.requester != null
          ? PersonNameSerializer.serialize(value.requester)
          : value.requester,
      rule_key: ApprovalRuleKeySerializer.serialize(value.ruleKey),
      to: value.to,
    };
  },
};
