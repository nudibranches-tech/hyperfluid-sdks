// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";

export interface RedTeamSeverityCounts {
  critical: number;
  high: number;
  informational: number;
  low: number;
  medium: number;
}

/** Converts `RedTeamSeverityCounts` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamSeverityCountsSerializer = {
  parse(json: any, path = "$"): RedTeamSeverityCounts {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["critical", "high", "informational", "low", "medium"]),
      critical: decodeInteger(json["critical"], path, "critical"),
      high: decodeInteger(json["high"], path, "high"),
      informational: decodeInteger(json["informational"], path, "informational"),
      low: decodeInteger(json["low"], path, "low"),
      medium: decodeInteger(json["medium"], path, "medium"),
    };
  },

  serialize(value: RedTeamSeverityCounts): any {
    return {
      ...extraProperties(value, ["critical", "high", "informational", "low", "medium"]),
      critical: value.critical,
      high: value.high,
      informational: value.informational,
      low: value.low,
      medium: value.medium,
    };
  },
};
