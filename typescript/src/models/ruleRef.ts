// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/**
 * A rule at the version it was evaluated in: what the audit trail of an apply or a Production
 * pin records, so that a rule switched off then on around it shows.
 */
export interface RuleRef {
  ruleId: string;
  ruleVersion: number;
}

/** Converts `RuleRef` values from (`parse`) and to (`serialize`) their JSON form. */
export const RuleRefSerializer = {
  parse(json: any, path = "$"): RuleRef {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["rule_id", "rule_version"]),
      ruleId: decodeString(json["rule_id"], path, "rule_id"),
      ruleVersion: decodeInteger(json["rule_version"], path, "rule_version"),
    };
  },

  serialize(value: RuleRef): any {
    return {
      ...extraProperties(value, ["ruleId", "ruleVersion"]),
      rule_id: value.ruleId,
      rule_version: value.ruleVersion,
    };
  },
};
