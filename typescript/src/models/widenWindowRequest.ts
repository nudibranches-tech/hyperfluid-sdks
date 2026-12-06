// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";
/** Raise the window the tools may read for the next turn. */
export interface WidenWindowRequest {
  /** 1 to 24. */
  hours: number;
}

/** Converts `WidenWindowRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const WidenWindowRequestSerializer = {
  parse(json: any, path = "$"): WidenWindowRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["hours"]),
      hours: decodeInteger(json["hours"], path, "hours"),
    };
  },

  serialize(value: WidenWindowRequest): any {
    return {
      ...extraProperties(value, ["hours"]),
      hours: value.hours,
    };
  },
};
