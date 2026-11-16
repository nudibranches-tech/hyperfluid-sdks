// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeNumber,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type Comparator, ComparatorSerializer } from "./comparator.js";
import { type ResourceKind, ResourceKindSerializer } from "./resourceKind.js";
/**
 * A rule plus its live evaluation, so the UI never has to reconstruct
 * pending/firing from raw timestamps itself.
 */
export interface AlertRuleDto {
  /**
   * Notification channels this rule delivers to. Empty: the rule follows
   * its signal's routing (the bindings, else every enabled channel).
   */
  channelIds: string[];
  comparator: Comparator | (string & {});
  createdAt: Date;
  criticalValue?: number | null | undefined;
  enabled: boolean;
  forSeconds: number;
  id: string;
  lastError?: string | null | undefined;
  lastValue?: number | null | undefined;
  organizationId: string;
  panelId: string;
  resourceKind: ResourceKind | (string & {});
  resourceName: string;
  resourceRef: string;
  /**
   * "firing" | "pending" | "ok" | "unknown", derived here so every caller
   * (console UI, CLI) renders the same thing without duplicating the rule.
   */
  state: string;
  updatedAt: Date;
  warningValue?: number | null | undefined;
}

/** Converts `AlertRuleDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const AlertRuleDtoSerializer = {
  parse(json: any, path = "$"): AlertRuleDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "channel_ids",
        "comparator",
        "created_at",
        "critical_value",
        "enabled",
        "for_seconds",
        "id",
        "last_error",
        "last_value",
        "organization_id",
        "panel_id",
        "resource_kind",
        "resource_name",
        "resource_ref",
        "state",
        "updated_at",
        "warning_value",
      ]),
      channelIds: decodeList(
        json["channel_ids"],
        path,
        "channel_ids",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      comparator: ComparatorSerializer.parse(
        json["comparator"],
        decodePath(path, "comparator")
      ),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      criticalValue:
        json["critical_value"] != null
          ? decodeNumber(json["critical_value"], path, "critical_value")
          : json["critical_value"],
      enabled: decodeBoolean(json["enabled"], path, "enabled"),
      forSeconds: decodeInteger(json["for_seconds"], path, "for_seconds"),
      id: decodeString(json["id"], path, "id"),
      lastError:
        json["last_error"] != null
          ? decodeString(json["last_error"], path, "last_error")
          : json["last_error"],
      lastValue:
        json["last_value"] != null
          ? decodeNumber(json["last_value"], path, "last_value")
          : json["last_value"],
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      panelId: decodeString(json["panel_id"], path, "panel_id"),
      resourceKind: ResourceKindSerializer.parse(
        json["resource_kind"],
        decodePath(path, "resource_kind")
      ),
      resourceName: decodeString(json["resource_name"], path, "resource_name"),
      resourceRef: decodeString(json["resource_ref"], path, "resource_ref"),
      state: decodeString(json["state"], path, "state"),
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
      warningValue:
        json["warning_value"] != null
          ? decodeNumber(json["warning_value"], path, "warning_value")
          : json["warning_value"],
    };
  },

  serialize(value: AlertRuleDto): any {
    return {
      ...extraProperties(value, [
        "channelIds",
        "comparator",
        "createdAt",
        "criticalValue",
        "enabled",
        "forSeconds",
        "id",
        "lastError",
        "lastValue",
        "organizationId",
        "panelId",
        "resourceKind",
        "resourceName",
        "resourceRef",
        "state",
        "updatedAt",
        "warningValue",
      ]),
      channel_ids: value.channelIds,
      comparator: ComparatorSerializer.serialize(value.comparator),
      created_at: value.createdAt,
      critical_value: value.criticalValue,
      enabled: value.enabled,
      for_seconds: value.forSeconds,
      id: value.id,
      last_error: value.lastError,
      last_value: value.lastValue,
      organization_id: value.organizationId,
      panel_id: value.panelId,
      resource_kind: ResourceKindSerializer.serialize(value.resourceKind),
      resource_name: value.resourceName,
      resource_ref: value.resourceRef,
      state: value.state,
      updated_at: value.updatedAt,
      warning_value: value.warningValue,
    };
  },
};
