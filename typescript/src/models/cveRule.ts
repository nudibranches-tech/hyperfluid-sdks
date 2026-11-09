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
import { type RuleOrigin, RuleOriginSerializer } from "./ruleOrigin.js";

export interface CveRule {
  actions: (CveAction | (string & {}))[];
  alertLevel: AlertLevel | (string & {});
  conditions: RuleConditions;
  description?: string | null | undefined;
  enabled: boolean;
  /** Minutes between first detection and enforcement. Alerts are never delayed. */
  graceMinutes: number;
  /** `preset:<preset>:<slug>` for a preset rule, a UUID otherwise. */
  id: string;
  mode: PolicyMode | (string & {});
  name: string;
  organizationId?: string | null | undefined;
  origin: RuleOrigin | (string & {});
  /** Workload kinds the rule applies to (empty = every kind). */
  workloadKinds?: string[] | undefined;
}

/** Converts `CveRule` values from (`parse`) and to (`serialize`) their JSON form. */
export const CveRuleSerializer = {
  parse(json: any, path = "$"): CveRule {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "actions",
        "alert_level",
        "conditions",
        "description",
        "enabled",
        "grace_minutes",
        "id",
        "mode",
        "name",
        "organization_id",
        "origin",
        "workload_kinds",
      ]),
      actions: decodeList(
        json["actions"],
        path,
        "actions",
        (item: any, p: string, i: number) =>
          CveActionSerializer.parse(item, decodePath(p, i))
      ),
      alertLevel: AlertLevelSerializer.parse(
        json["alert_level"],
        decodePath(path, "alert_level")
      ),
      conditions: RuleConditionsSerializer.parse(
        json["conditions"],
        decodePath(path, "conditions")
      ),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      enabled: decodeBoolean(json["enabled"], path, "enabled"),
      graceMinutes: decodeInteger(json["grace_minutes"], path, "grace_minutes"),
      id: decodeString(json["id"], path, "id"),
      mode: PolicyModeSerializer.parse(json["mode"], decodePath(path, "mode")),
      name: decodeString(json["name"], path, "name"),
      organizationId:
        json["organization_id"] != null
          ? decodeString(json["organization_id"], path, "organization_id")
          : json["organization_id"],
      origin: RuleOriginSerializer.parse(json["origin"], decodePath(path, "origin")),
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

  serialize(value: CveRule): any {
    return {
      ...extraProperties(value, [
        "actions",
        "alertLevel",
        "conditions",
        "description",
        "enabled",
        "graceMinutes",
        "id",
        "mode",
        "name",
        "organizationId",
        "origin",
        "workloadKinds",
      ]),
      actions: value.actions.map((item: any) => CveActionSerializer.serialize(item)),
      alert_level: AlertLevelSerializer.serialize(value.alertLevel),
      conditions: RuleConditionsSerializer.serialize(value.conditions),
      description: value.description,
      enabled: value.enabled,
      grace_minutes: value.graceMinutes,
      id: value.id,
      mode: PolicyModeSerializer.serialize(value.mode),
      name: value.name,
      organization_id: value.organizationId,
      origin: RuleOriginSerializer.serialize(value.origin),
      workload_kinds: value.workloadKinds,
    };
  },
};
