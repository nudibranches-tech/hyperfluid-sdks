// this file is @generated
import { extraProperties } from "../json.js";

export interface FixableCounts {
  critical: number;
  high: number;
  total: number;
}

/** Converts `FixableCounts` values from (`parse`) and to (`serialize`) their JSON form. */
export const FixableCountsSerializer = {
  parse(json: any): FixableCounts {
    return {
      ...extraProperties(json, ["critical", "high", "total"]),
      critical: json["critical"],
      high: json["high"],
      total: json["total"],
    };
  },

  serialize(value: FixableCounts): any {
    return {
      ...extraProperties(value, ["critical", "high", "total"]),
      critical: value.critical,
      high: value.high,
      total: value.total,
    };
  },
};
