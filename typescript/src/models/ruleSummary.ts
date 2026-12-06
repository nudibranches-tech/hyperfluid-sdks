// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodePath } from "../decode.js";
import { type ApprovalRuleKey, ApprovalRuleKeySerializer } from "./approvalRuleKey.js";
import { type RiskTag, RiskTagSerializer } from "./riskTag.js";

export interface RuleSummary {
  /**
   * Members other than the viewer, and than the requester, who could also
   * decide: 0, 1, 2, or 3 for "3 or more". Absent for a requester who
   * cannot read the environment.
   */
  otherEligible?: number | null | undefined;
  /** The platform's floor for the rule, when it has one. */
  platformFloor?: number | null | undefined;
  /**
   * Approvers needed today: the stricter of the count taken when the request
   * was opened and the organization's rule now.
   */
  requiredNow: number;
  ruleKey: ApprovalRuleKey | (string & {});
  /** Why the request counts as sensitive. */
  sensitiveReasons: (RiskTag | (string & {}))[];
}

/** Converts `RuleSummary` values from (`parse`) and to (`serialize`) their JSON form. */
export const RuleSummarySerializer = {
  parse(json: any, path = "$"): RuleSummary {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "other_eligible",
        "platform_floor",
        "required_now",
        "rule_key",
        "sensitive_reasons",
      ]),
      otherEligible:
        json["other_eligible"] != null
          ? decodeInteger(json["other_eligible"], path, "other_eligible")
          : json["other_eligible"],
      platformFloor:
        json["platform_floor"] != null
          ? decodeInteger(json["platform_floor"], path, "platform_floor")
          : json["platform_floor"],
      requiredNow: decodeInteger(json["required_now"], path, "required_now"),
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

  serialize(value: RuleSummary): any {
    return {
      ...extraProperties(value, [
        "otherEligible",
        "platformFloor",
        "requiredNow",
        "ruleKey",
        "sensitiveReasons",
      ]),
      other_eligible: value.otherEligible,
      platform_floor: value.platformFloor,
      required_now: value.requiredNow,
      rule_key: ApprovalRuleKeySerializer.serialize(value.ruleKey),
      sensitive_reasons: value.sensitiveReasons.map((item: any) =>
        RiskTagSerializer.serialize(item)
      ),
    };
  },
};
