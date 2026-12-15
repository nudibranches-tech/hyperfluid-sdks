// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath, decodeString } from "../decode.js";
import { type Approver, ApproverSerializer } from "./approver.js";
import { type YggRuleCondition, YggRuleConditionSerializer } from "./yggRuleCondition.js";
/** A rule to create, or what an existing rule becomes. */
export interface RuleDraft {
  approver: Approver;
  enabled?: boolean | undefined;
  reason: string;
  when: YggRuleCondition;
}

/** Converts `RuleDraft` values from (`parse`) and to (`serialize`) their JSON form. */
export const RuleDraftSerializer = {
  parse(json: any, path = "$"): RuleDraft {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["approver", "enabled", "reason", "when"]),
      approver: ApproverSerializer.parse(json["approver"], decodePath(path, "approver")),
      enabled:
        json["enabled"] != null
          ? decodeBoolean(json["enabled"], path, "enabled")
          : undefined,
      reason: decodeString(json["reason"], path, "reason"),
      when: YggRuleConditionSerializer.parse(json["when"], decodePath(path, "when")),
    };
  },

  serialize(value: RuleDraft): any {
    return {
      ...extraProperties(value, ["approver", "enabled", "reason", "when"]),
      approver: ApproverSerializer.serialize(value.approver),
      enabled: value.enabled,
      reason: value.reason,
      when: YggRuleConditionSerializer.serialize(value.when),
    };
  },
};
