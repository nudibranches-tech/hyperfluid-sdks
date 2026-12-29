// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type CveRuleAction, CveRuleActionSerializer } from "./cveRuleAction.js";
/** Audit payload for a change of one of the organization's own CVE policy rules. */
export interface CveRuleChangedLog {
  action: CveRuleAction | (string & {});
  /**
   * The rule's id, named `resource_id` so the audit-log API's
   * `event->'data'->>'resource_id'` filter reaches this event.
   */
  resourceId: string;
  /** The rule's name after the change; for a deletion, the name it had. */
  ruleName: string;
}

/** Converts `CveRuleChangedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const CveRuleChangedLogSerializer = {
  parse(json: any, path = "$"): CveRuleChangedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["action", "resource_id", "rule_name"]),
      action: CveRuleActionSerializer.parse(json["action"], decodePath(path, "action")),
      resourceId: decodeString(json["resource_id"], path, "resource_id"),
      ruleName: decodeString(json["rule_name"], path, "rule_name"),
    };
  },

  serialize(value: CveRuleChangedLog): any {
    return {
      ...extraProperties(value, ["action", "resourceId", "ruleName"]),
      action: CveRuleActionSerializer.serialize(value.action),
      resource_id: value.resourceId,
      rule_name: value.ruleName,
    };
  },
};
