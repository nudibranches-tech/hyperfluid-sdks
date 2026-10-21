// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";

export interface SetOrgSettingsBody {
  scanIntervalHours?: number | null | undefined;
}

/** Converts `SetOrgSettingsBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const SetOrgSettingsBodySerializer = {
  parse(json: any, path = "$"): SetOrgSettingsBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["scan_interval_hours"]),
      scanIntervalHours:
        json["scan_interval_hours"] != null
          ? decodeInteger(json["scan_interval_hours"], path, "scan_interval_hours")
          : json["scan_interval_hours"],
    };
  },

  serialize(value: SetOrgSettingsBody): any {
    return {
      ...extraProperties(value, ["scanIntervalHours"]),
      scan_interval_hours: value.scanIntervalHours,
    };
  },
};
