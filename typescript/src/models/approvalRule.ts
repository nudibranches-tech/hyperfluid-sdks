// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject, decodePath } from "../decode.js";
import { type ApprovalRuleKey, ApprovalRuleKeySerializer } from "./approvalRuleKey.js";
/** A rule as an organization sees it. */
export interface ApprovalRule {
  /** No row is stored for the key: the built-in count applies. */
  isDefault: boolean;
  key: ApprovalRuleKey | (string & {});
  requiredApprovals: number;
}

/** Converts `ApprovalRule` values from (`parse`) and to (`serialize`) their JSON form. */
export const ApprovalRuleSerializer = {
  parse(json: any, path = "$"): ApprovalRule {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["is_default", "key", "required_approvals"]),
      isDefault: decodeBoolean(json["is_default"], path, "is_default"),
      key: ApprovalRuleKeySerializer.parse(json["key"], decodePath(path, "key")),
      requiredApprovals: decodeInteger(
        json["required_approvals"],
        path,
        "required_approvals"
      ),
    };
  },

  serialize(value: ApprovalRule): any {
    return {
      ...extraProperties(value, ["isDefault", "key", "requiredApprovals"]),
      is_default: value.isDefault,
      key: ApprovalRuleKeySerializer.serialize(value.key),
      required_approvals: value.requiredApprovals,
    };
  },
};
