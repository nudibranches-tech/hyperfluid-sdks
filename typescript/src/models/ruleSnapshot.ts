// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type Approver, ApproverSerializer } from "./approver.js";
import { type YggRuleCondition, YggRuleConditionSerializer } from "./yggRuleCondition.js";
/** A rule as one history row keeps it. */
export interface RuleSnapshot {
  approver: Approver;
  enabled: boolean;
  reason: string;
  version: number;
  when: YggRuleCondition;
}

/** Converts `RuleSnapshot` values from (`parse`) and to (`serialize`) their JSON form. */
export const RuleSnapshotSerializer = {
  parse(json: any, path = "$"): RuleSnapshot {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["approver", "enabled", "reason", "version", "when"]),
      approver: ApproverSerializer.parse(json["approver"], decodePath(path, "approver")),
      enabled: decodeBoolean(json["enabled"], path, "enabled"),
      reason: decodeString(json["reason"], path, "reason"),
      version: decodeInteger(json["version"], path, "version"),
      when: YggRuleConditionSerializer.parse(json["when"], decodePath(path, "when")),
    };
  },

  serialize(value: RuleSnapshot): any {
    return {
      ...extraProperties(value, ["approver", "enabled", "reason", "version", "when"]),
      approver: ApproverSerializer.serialize(value.approver),
      enabled: value.enabled,
      reason: value.reason,
      version: value.version,
      when: YggRuleConditionSerializer.serialize(value.when),
    };
  },
};
