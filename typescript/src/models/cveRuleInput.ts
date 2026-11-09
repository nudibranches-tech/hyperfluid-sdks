// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type AlertLevel, AlertLevelSerializer } from "./alertLevel.js";
import { type CveAction, CveActionSerializer } from "./cveAction.js";
import { type PolicyMode, PolicyModeSerializer } from "./policyMode.js";
import { type RuleConditions, RuleConditionsSerializer } from "./ruleConditions.js";
/** The writable part of a rule (create and replace). */
export interface CveRuleInput {
  actions: CveAction[];
  alertLevel?: AlertLevel | undefined;
  conditions: RuleConditions;
  description?: string | null | undefined;
  enabled?: boolean | undefined;
  graceMinutes?: number | undefined;
  mode: PolicyMode;
  name: string;
  workloadKinds?: string[] | undefined;
}

/** Converts `CveRuleInput` values from (`parse`) and to (`serialize`) their JSON form. */
export const CveRuleInputSerializer = {
  parse(json: any, path = "$"): CveRuleInput {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "actions",
        "alert_level",
        "conditions",
        "description",
        "enabled",
        "grace_minutes",
        "mode",
        "name",
        "workload_kinds",
      ]),
      actions: decodeList(
        json["actions"],
        path,
        "actions",
        (item: any, p: string, i: number) =>
          CveActionSerializer.parse(item, decodePath(p, i))
      ),
      alertLevel:
        json["alert_level"] != null
          ? AlertLevelSerializer.parse(
              json["alert_level"],
              decodePath(path, "alert_level")
            )
          : undefined,
      conditions: RuleConditionsSerializer.parse(
        json["conditions"],
        decodePath(path, "conditions")
      ),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      enabled:
        json["enabled"] != null
          ? decodeBoolean(json["enabled"], path, "enabled")
          : undefined,
      graceMinutes:
        json["grace_minutes"] != null
          ? decodeInteger(json["grace_minutes"], path, "grace_minutes")
          : undefined,
      mode: PolicyModeSerializer.parse(json["mode"], decodePath(path, "mode")),
      name: decodeString(json["name"], path, "name"),
      workloadKinds:
        json["workload_kinds"] != null
          ? decodeList(
              json["workload_kinds"],
              path,
              "workload_kinds",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
    };
  },

  serialize(value: CveRuleInput): any {
    return {
      ...extraProperties(value, [
        "actions",
        "alertLevel",
        "conditions",
        "description",
        "enabled",
        "graceMinutes",
        "mode",
        "name",
        "workloadKinds",
      ]),
      actions: value.actions.map((item: any) => CveActionSerializer.serialize(item)),
      alert_level:
        value.alertLevel != null
          ? AlertLevelSerializer.serialize(value.alertLevel)
          : undefined,
      conditions: RuleConditionsSerializer.serialize(value.conditions),
      description: value.description,
      enabled: value.enabled,
      grace_minutes: value.graceMinutes,
      mode: PolicyModeSerializer.serialize(value.mode),
      name: value.name,
      workload_kinds: value.workloadKinds,
    };
  },
};
