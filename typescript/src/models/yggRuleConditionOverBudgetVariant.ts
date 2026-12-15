// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/** The monthly ceiling of the app's model keys, in Production, is above this many credits. */
export interface YggRuleConditionOverBudgetVariant {
  monthlyCredits: number;
  type: "over_budget";
}

/** Converts `YggRuleConditionOverBudgetVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const YggRuleConditionOverBudgetVariantSerializer = {
  parse(json: any, path = "$"): YggRuleConditionOverBudgetVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["monthly_credits", "type"]),
      monthlyCredits: decodeInteger(json["monthly_credits"], path, "monthly_credits"),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "over_budget")
          : "over_budget",
    };
  },

  serialize(value: YggRuleConditionOverBudgetVariant): any {
    return {
      ...extraProperties(value, ["monthlyCredits", "type"]),
      monthly_credits: value.monthlyCredits,
      type: value.type ?? "over_budget",
    };
  },
};
