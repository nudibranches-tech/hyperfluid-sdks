// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";

export interface OrgWorkloadScanSettingsResponse {
  effectiveHours: number;
  orgOverrideHours?: number | null | undefined;
  platformEffectiveHours: number;
}

/** Converts `OrgWorkloadScanSettingsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const OrgWorkloadScanSettingsResponseSerializer = {
  parse(json: any, path = "$"): OrgWorkloadScanSettingsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "effective_hours",
        "org_override_hours",
        "platform_effective_hours",
      ]),
      effectiveHours: decodeInteger(json["effective_hours"], path, "effective_hours"),
      orgOverrideHours:
        json["org_override_hours"] != null
          ? decodeInteger(json["org_override_hours"], path, "org_override_hours")
          : json["org_override_hours"],
      platformEffectiveHours: decodeInteger(
        json["platform_effective_hours"],
        path,
        "platform_effective_hours"
      ),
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
