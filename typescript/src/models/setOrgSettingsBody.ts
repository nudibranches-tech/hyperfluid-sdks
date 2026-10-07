// this file is @generated
import { extraProperties } from "../json.js";

export interface SetOrgSettingsBody {
  scanIntervalHours?: number | null | undefined;
}

/** Converts `SetOrgSettingsBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const SetOrgSettingsBodySerializer = {
  parse(json: any): SetOrgSettingsBody {
    return {
      ...extraProperties(json, ["scan_interval_hours"]),
      scanIntervalHours: json["scan_interval_hours"],
    };
  },

  serialize(value: SetOrgSettingsBody): any {
    return {
      ...extraProperties(value, ["scanIntervalHours"]),
      scan_interval_hours: value.scanIntervalHours,
    };
  },
};
