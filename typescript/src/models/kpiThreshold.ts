// this file is @generated
import { extraProperties } from "../json.js";
import { decodeNumber, decodeObject, decodeString } from "../decode.js";
/**
 * A colored KPI threshold (issue #2959): when the stat value crosses `at`,
 * render it in `color`.
 */
export interface KpiThreshold {
  at: number;
  /** "success" | "warning" | "danger". */
  color: string;
}

/** Converts `KpiThreshold` values from (`parse`) and to (`serialize`) their JSON form. */
export const KpiThresholdSerializer = {
  parse(json: any, path = "$"): KpiThreshold {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["at", "color"]),
      at: decodeNumber(json["at"], path, "at"),
      color: decodeString(json["color"], path, "color"),
    };
  },

  serialize(value: KpiThreshold): any {
    return {
      ...extraProperties(value, ["at", "color"]),
      at: value.at,
      color: value.color,
    };
  },
};
