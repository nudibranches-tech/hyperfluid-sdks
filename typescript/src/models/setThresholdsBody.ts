// this file is @generated
import { extraProperties } from "../json.js";

export interface SetThresholdsBody {
  criticalPct: number;
  warningPct: number;
}

/** Converts `SetThresholdsBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const SetThresholdsBodySerializer = {
  parse(json: any): SetThresholdsBody {
    return {
      ...extraProperties(json, ["critical_pct", "warning_pct"]),
      criticalPct: json["critical_pct"],
      warningPct: json["warning_pct"],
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
