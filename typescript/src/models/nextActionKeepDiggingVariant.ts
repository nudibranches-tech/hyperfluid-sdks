// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface NextActionKeepDiggingVariant {
  kind: "keep_digging";
}

/** Converts `NextActionKeepDiggingVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const NextActionKeepDiggingVariantSerializer = {
  parse(json: any, path = "$"): NextActionKeepDiggingVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind"]),
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "keep_digging")
          : "keep_digging",
    };
  },

  serialize(value: NextActionKeepDiggingVariant): any {
    return {
      ...extraProperties(value, ["kind"]),
      kind: value.kind ?? "keep_digging",
    };
  },
};
