// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ApprovalRuleChangedLog,
  ApprovalRuleChangedLogSerializer,
} from "./approvalRuleChangedLog.js";
/** An organization's approver count for a rule key changed, through an approved `approval_rule_change` request. */
export interface AuditLogEventApprovalRuleChangedVariant {
  data: ApprovalRuleChangedLog;
  type: "approval_rule_changed";
}

/** Converts `AuditLogEventApprovalRuleChangedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventApprovalRuleChangedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventApprovalRuleChangedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: ApprovalRuleChangedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "approval_rule_changed")
          : "approval_rule_changed",
    };
  },

  serialize(value: AuditLogEventApprovalRuleChangedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: ApprovalRuleChangedLogSerializer.serialize(value.data),
      type: value.type ?? "approval_rule_changed",
    };
  },
};
