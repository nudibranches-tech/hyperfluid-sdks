// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
import { type Comparator, ComparatorSerializer } from "./comparator.js";
import { type ResourceKind, ResourceKindSerializer } from "./resourceKind.js";
/**
 * A rule plus its live evaluation, so the UI never has to reconstruct
 * pending/firing from raw timestamps itself.
 */
export interface AlertRuleDto {
  comparator: Comparator;
  createdAt: Date;
  criticalValue?: number | null | undefined;
  enabled: boolean;
  forSeconds: number;
  id: string;
  lastError?: string | null | undefined;
  lastValue?: number | null | undefined;
  organizationId: string;
  panelId: string;
  resourceKind: ResourceKind;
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
  parse(json: any): AlertRuleDto {
    return {
      ...extraProperties(json, [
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
      comparator: ComparatorSerializer.parse(json["comparator"]),
      createdAt: parseDateTime(json["created_at"]),
      criticalValue: json["critical_value"],
      enabled: json["enabled"],
      forSeconds: json["for_seconds"],
      id: json["id"],
      lastError: json["last_error"],
      lastValue: json["last_value"],
      organizationId: json["organization_id"],
      panelId: json["panel_id"],
      resourceKind: ResourceKindSerializer.parse(json["resource_kind"]),
      resourceName: json["resource_name"],
      resourceRef: json["resource_ref"],
      state: json["state"],
      updatedAt: parseDateTime(json["updated_at"]),
      warningValue: json["warning_value"],
    };
  },

  serialize(value: AlertRuleDto): any {
    return {
      ...extraProperties(value, [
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
