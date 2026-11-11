// this file is @generated
import { extraProperties } from "../json.js";
import { decodeNumber, decodeObject, decodeString } from "../decode.js";

export interface SystemOneAnswerNoulVariant {
  /** P(yes). */
  noul: number;
  type: "noul";
}

/** Converts `SystemOneAnswerNoulVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const SystemOneAnswerNoulVariantSerializer = {
  parse(json: any, path = "$"): SystemOneAnswerNoulVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["noul", "type"]),
      noul: decodeNumber(json["noul"], path, "noul"),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "noul")
          : "noul",
    };
  },

  serialize(value: SystemOneAnswerNoulVariant): any {
    return {
      ...extraProperties(value, ["noul", "type"]),
      noul: value.noul,
      type: value.type ?? "noul",
    };
  },
};
