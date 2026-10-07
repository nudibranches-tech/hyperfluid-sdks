// this file is @generated
import { extraProperties } from "../json.js";
/** Static label - fixed category path */
export interface LabelTypeStaticVariant {
  type: "static";
}

/** Converts `LabelTypeStaticVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const LabelTypeStaticVariantSerializer = {
  parse(json: any): LabelTypeStaticVariant {
    return {
      ...extraProperties(json, ["type"]),
      type: json["type"] ?? "static",
    };
  },

  serialize(value: LabelTypeStaticVariant): any {
    return {
      ...extraProperties(value, ["type"]),
      type: value.type ?? "static",
    };
  },
};
