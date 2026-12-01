// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/** An organization's approver count for one rule key changed. */
export interface ApprovalRuleChangedLog {
  organizationId: string;
  previousRequiredApprovals: number;
  /** The `approval_rule_change` request that carried the change. */
  requestId: string;
  requiredApprovals: number;
  ruleKey: string;
}

/** Converts `ApprovalRuleChangedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const ApprovalRuleChangedLogSerializer = {
  parse(json: any, path = "$"): ApprovalRuleChangedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "organization_id",
        "previous_required_approvals",
        "request_id",
        "required_approvals",
        "rule_key",
      ]),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      previousRequiredApprovals: decodeInteger(
        json["previous_required_approvals"],
        path,
        "previous_required_approvals"
      ),
      requestId: decodeString(json["request_id"], path, "request_id"),
      requiredApprovals: decodeInteger(
        json["required_approvals"],
        path,
        "required_approvals"
      ),
      ruleKey: decodeString(json["rule_key"], path, "rule_key"),
    };
  },

  serialize(value: ApprovalRuleChangedLog): any {
    return {
      ...extraProperties(value, [
        "organizationId",
        "previousRequiredApprovals",
        "requestId",
        "requiredApprovals",
        "ruleKey",
      ]),
      organization_id: value.organizationId,
      previous_required_approvals: value.previousRequiredApprovals,
      request_id: value.requestId,
      required_approvals: value.requiredApprovals,
      rule_key: value.ruleKey,
    };
  },
};
