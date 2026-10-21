// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";

export interface SetThresholdsBody {
  criticalPct: number;
  warningPct: number;
}

/** Converts `SetThresholdsBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const SetThresholdsBodySerializer = {
  parse(json: any, path = "$"): SetThresholdsBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["critical_pct", "warning_pct"]),
      criticalPct: decodeInteger(json["critical_pct"], path, "critical_pct"),
      warningPct: decodeInteger(json["warning_pct"], path, "warning_pct"),
    };
  },

  serialize(value: SetThresholdsBody): any {
    return {
      ...extraProperties(value, ["criticalPct", "warningPct"]),
      critical_pct: value.criticalPct,
      warning_pct: value.warningPct,
    };
  },
};
