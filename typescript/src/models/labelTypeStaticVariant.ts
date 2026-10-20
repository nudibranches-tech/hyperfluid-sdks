// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** Static label - fixed category path */
export interface LabelTypeStaticVariant {
  type: "static";
}

/** Converts `LabelTypeStaticVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const LabelTypeStaticVariantSerializer = {
  parse(json: any, path = "$"): LabelTypeStaticVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["type"]),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "static")
          : "static",
    };
  },

  serialize(value: LabelTypeStaticVariant): any {
    return {
      ...extraProperties(value, ["type"]),
      type: value.type ?? "static",
    };
  },
};
