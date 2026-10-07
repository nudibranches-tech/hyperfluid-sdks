// this file is @generated
import { extraProperties } from "../json.js";

export interface OrgWorkloadScanSettingsResponse {
  effectiveHours: number;
  orgOverrideHours?: number | null | undefined;
  platformEffectiveHours: number;
}

/** Converts `OrgWorkloadScanSettingsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const OrgWorkloadScanSettingsResponseSerializer = {
  parse(json: any): OrgWorkloadScanSettingsResponse {
    return {
      ...extraProperties(json, [
        "effective_hours",
        "org_override_hours",
        "platform_effective_hours",
      ]),
      effectiveHours: json["effective_hours"],
      orgOverrideHours: json["org_override_hours"],
      platformEffectiveHours: json["platform_effective_hours"],
    };
  },

  serialize(value: OrgWorkloadScanSettingsResponse): any {
    return {
      ...extraProperties(value, [
        "effectiveHours",
        "orgOverrideHours",
        "platformEffectiveHours",
      ]),
      effective_hours: value.effectiveHours,
      org_override_hours: value.orgOverrideHours,
      platform_effective_hours: value.platformEffectiveHours,
    };
  },
};
