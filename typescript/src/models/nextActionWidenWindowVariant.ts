// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface NextActionWidenWindowVariant {
  hours: number;
  kind: "widen_window";
}

/** Converts `NextActionWidenWindowVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const NextActionWidenWindowVariantSerializer = {
  parse(json: any, path = "$"): NextActionWidenWindowVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["hours", "kind"]),
      hours: decodeInteger(json["hours"], path, "hours"),
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "widen_window")
          : "widen_window",
    };
  },

  serialize(value: NextActionWidenWindowVariant): any {
    return {
      ...extraProperties(value, ["hours", "kind"]),
      hours: value.hours,
      kind: value.kind ?? "widen_window",
    };
  },
};
