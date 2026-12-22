// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * Audit payload for a change of one of the organization's own security rules. Values are
 * written as text (`24`, `true`…) so the event enum keeps its `Eq` derive.
 */
export interface SecurityRuleChangedLog {
  /**
   * The value that applied before the change (the organization's, the platform default or
   * the built-in one).
   */
  previous: string;
  /** The rule's key, for example `llm_async_retention_hours`. */
  rule: string;
  /** The organization's own value after the change. */
  value: string;
}

/** Converts `SecurityRuleChangedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const SecurityRuleChangedLogSerializer = {
  parse(json: any, path = "$"): SecurityRuleChangedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["previous", "rule", "value"]),
      previous: decodeString(json["previous"], path, "previous"),
      rule: decodeString(json["rule"], path, "rule"),
      value: decodeString(json["value"], path, "value"),
    };
  },

  serialize(value: SecurityRuleChangedLog): any {
    return {
      ...extraProperties(value, ["previous", "rule", "value"]),
      previous: value.previous,
      rule: value.rule,
      value: value.value,
    };
  },
};
