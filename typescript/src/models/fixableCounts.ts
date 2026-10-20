// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";

export interface FixableCounts {
  critical: number;
  high: number;
  total: number;
}

/** Converts `FixableCounts` values from (`parse`) and to (`serialize`) their JSON form. */
export const FixableCountsSerializer = {
  parse(json: any, path = "$"): FixableCounts {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["critical", "high", "total"]),
      critical: decodeInteger(json["critical"], path, "critical"),
      high: decodeInteger(json["high"], path, "high"),
      total: decodeInteger(json["total"], path, "total"),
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
