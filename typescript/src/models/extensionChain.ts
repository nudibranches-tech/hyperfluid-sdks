// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";
/**
 * How many times the slot was lengthened and for how long in all, inside the
 * window the extension cap counts (D-C2-8).
 */
export interface ExtensionChain {
  count: number;
  cumulativeHours: number;
}

/** Converts `ExtensionChain` values from (`parse`) and to (`serialize`) their JSON form. */
export const ExtensionChainSerializer = {
  parse(json: any, path = "$"): ExtensionChain {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["count", "cumulative_hours"]),
      count: decodeInteger(json["count"], path, "count"),
      cumulativeHours: decodeInteger(json["cumulative_hours"], path, "cumulative_hours"),
    };
  },

  serialize(value: ExtensionChain): any {
    return {
      ...extraProperties(value, ["count", "cumulativeHours"]),
      count: value.count,
      cumulative_hours: value.cumulativeHours,
    };
  },
};
