// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath } from "../decode.js";
import { type ApprovalRuleKey, ApprovalRuleKeySerializer } from "./approvalRuleKey.js";

export interface ApprovalRuleChangeRequest {
  key: ApprovalRuleKey;
  /** The new number of approvers, 1 or 2. */
  requiredApprovals: number;
}

/** Converts `ApprovalRuleChangeRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const ApprovalRuleChangeRequestSerializer = {
  parse(json: any, path = "$"): ApprovalRuleChangeRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["key", "required_approvals"]),
      key: ApprovalRuleKeySerializer.parse(json["key"], decodePath(path, "key")),
      requiredApprovals: decodeInteger(
        json["required_approvals"],
        path,
        "required_approvals"
      ),
    };
  },

  serialize(value: ApprovalRuleChangeRequest): any {
    return {
      ...extraProperties(value, ["key", "requiredApprovals"]),
      key: ApprovalRuleKeySerializer.serialize(value.key),
      required_approvals: value.requiredApprovals,
    };
  },
};
