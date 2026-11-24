// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";

export interface RedTeamVerdictCounts {
  confirmed: number;
  needsValidation: number;
  rejected: number;
}

/** Converts `RedTeamVerdictCounts` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamVerdictCountsSerializer = {
  parse(json: any, path = "$"): RedTeamVerdictCounts {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["confirmed", "needs_validation", "rejected"]),
      confirmed: decodeInteger(json["confirmed"], path, "confirmed"),
      needsValidation: decodeInteger(json["needs_validation"], path, "needs_validation"),
      rejected: decodeInteger(json["rejected"], path, "rejected"),
    };
  },

  serialize(value: RedTeamVerdictCounts): any {
    return {
      ...extraProperties(value, ["confirmed", "needsValidation", "rejected"]),
      confirmed: value.confirmed,
      needs_validation: value.needsValidation,
      rejected: value.rejected,
    };
  },
};
