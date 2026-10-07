// this file is @generated
import { extraProperties } from "../json.js";
import { type Comparator, ComparatorSerializer } from "./comparator.js";
import { type ResourceKind, ResourceKindSerializer } from "./resourceKind.js";
/** Write payload; maps 1:1 to [`AlertRuleInput`]. */
export interface AlertRuleBody {
  comparator: Comparator;
  criticalValue?: number | null | undefined;
  enabled?: boolean | undefined;
  /**
   * Mirrors the column's own default: vmalert-style rules are usually left
   * at five minutes unless a customer has a reason to tighten or loosen it.
   */
  forSeconds?: number | undefined;
  /**
   * `PanelSpec::id` from the catalog, e.g. `trino_queued_queries` — see
   * `GET /alertable-panels`.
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
  parse(json: any): AlertRuleBody {
    return {
      ...extraProperties(json, [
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
      comparator: ComparatorSerializer.parse(json["comparator"]),
      criticalValue: json["critical_value"],
      enabled: json["enabled"],
      forSeconds: json["for_seconds"],
      panelId: json["panel_id"],
      resourceKind: ResourceKindSerializer.parse(json["resource_kind"]),
      resourceName: json["resource_name"],
      resourceRef: json["resource_ref"],
      warningValue: json["warning_value"],
    };
  },

  serialize(value: AlertRuleBody): any {
    return {
      ...extraProperties(value, [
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
