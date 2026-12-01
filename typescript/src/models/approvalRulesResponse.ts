// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import { type ApprovalRule, ApprovalRuleSerializer } from "./approvalRule.js";

export interface ApprovalRulesResponse {
  rules: ApprovalRule[];
}

/** Converts `ApprovalRulesResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ApprovalRulesResponseSerializer = {
  parse(json: any, path = "$"): ApprovalRulesResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["rules"]),
      rules: decodeList(json["rules"], path, "rules", (item: any, p: string, i: number) =>
        ApprovalRuleSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: ApprovalRulesResponse): any {
    return {
      ...extraProperties(value, ["rules"]),
      rules: value.rules.map((item: any) => ApprovalRuleSerializer.serialize(item)),
    };
  },
};
