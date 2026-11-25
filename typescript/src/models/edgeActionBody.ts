// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** Why the edge is cut or restored. Required: every change is accountable. */
export interface EdgeActionBody {
  reason: string;
}

/** Converts `EdgeActionBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const EdgeActionBodySerializer = {
  parse(json: any, path = "$"): EdgeActionBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["reason"]),
      reason: decodeString(json["reason"], path, "reason"),
    };
  },

  serialize(value: EdgeActionBody): any {
    return {
      ...extraProperties(value, ["reason"]),
      reason: value.reason,
    };
  },
};
