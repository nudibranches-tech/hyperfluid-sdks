// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeList,
  decodeNumber,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type Comparator, ComparatorSerializer } from "./comparator.js";
import { type ResourceKind, ResourceKindSerializer } from "./resourceKind.js";
/** Write payload; maps 1:1 to `AlertRuleInput`. */
export interface AlertRuleBody {
  /**
   * Notification channels of the organization this rule delivers to.
   * Omitted: unchanged on update, none on create. `[]`: the rule follows
   * its signal's routing again.
   */
  channelIds?: string[] | null | undefined;
  comparator: Comparator;
  criticalValue?: number | null | undefined;
  enabled?: boolean | undefined;
  /**
   * Mirrors the column's own default: vmalert-style rules are usually left
   * at five minutes unless a customer has a reason to tighten or loosen it.
   */
  forSeconds?: number | undefined;
  /**
   * Id of the panel in the catalog, e.g. `trino_queued_queries`. The list comes from `GET
   * /alertable-panels`.
   */
  panelId: string;
  resourceKind: ResourceKind;
  resourceName: string;
  /**
   * The console-side identity of the watched resource — the same value the
   * Monitoring page resolves to a `MonitoringTarget` for this kind.
   */
  resourceRef: string;
  warningValue?: number | null | undefined;
}

/** Converts `AlertRuleBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const AlertRuleBodySerializer = {
  parse(json: any, path = "$"): AlertRuleBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "channel_ids",
        "comparator",
        "critical_value",
        "enabled",
        "for_seconds",
        "panel_id",
        "resource_kind",
        "resource_name",
        "resource_ref",
        "warning_value",
      ]),
      channelIds:
        json["channel_ids"] != null
          ? decodeList(
              json["channel_ids"],
              path,
              "channel_ids",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : json["channel_ids"],
      comparator: ComparatorSerializer.parse(
        json["comparator"],
        decodePath(path, "comparator")
      ),
      criticalValue:
        json["critical_value"] != null
          ? decodeNumber(json["critical_value"], path, "critical_value")
          : json["critical_value"],
      enabled:
        json["enabled"] != null
          ? decodeBoolean(json["enabled"], path, "enabled")
          : undefined,
      forSeconds:
        json["for_seconds"] != null
          ? decodeInteger(json["for_seconds"], path, "for_seconds")
          : undefined,
      panelId: decodeString(json["panel_id"], path, "panel_id"),
      resourceKind: ResourceKindSerializer.parse(
        json["resource_kind"],
        decodePath(path, "resource_kind")
      ),
      resourceName: decodeString(json["resource_name"], path, "resource_name"),
      resourceRef: decodeString(json["resource_ref"], path, "resource_ref"),
      warningValue:
        json["warning_value"] != null
          ? decodeNumber(json["warning_value"], path, "warning_value")
          : json["warning_value"],
    };
  },

  serialize(value: AlertRuleBody): any {
    return {
      ...extraProperties(value, [
        "channelIds",
        "comparator",
        "criticalValue",
        "enabled",
        "forSeconds",
        "panelId",
        "resourceKind",
        "resourceName",
        "resourceRef",
        "warningValue",
      ]),
      channel_ids: value.channelIds,
      comparator: ComparatorSerializer.serialize(value.comparator),
      critical_value: value.criticalValue,
      enabled: value.enabled,
      for_seconds: value.forSeconds,
      panel_id: value.panelId,
      resource_kind: ResourceKindSerializer.serialize(value.resourceKind),
      resource_name: value.resourceName,
      resource_ref: value.resourceRef,
      warning_value: value.warningValue,
    };
  },
};
