// this file is @generated
import { extraProperties, pickProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
import { type DynamicLabel, DynamicLabelSerializer } from "./dynamicLabel.js";
/** Dynamic label - category path with extracted placeholders */
export interface LabelTypeDynamicVariant extends DynamicLabel {
  type: "dynamic";
}

/** Converts `LabelTypeDynamicVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const LabelTypeDynamicVariantSerializer = {
  parse(json: any, path = "$"): LabelTypeDynamicVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["type", "format", "placeholders"]),
      ...pickProperties(DynamicLabelSerializer.parse(json, path), [
        "format",
        "placeholders",
      ]),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "dynamic")
          : "dynamic",
    };
  },

  serialize(value: LabelTypeDynamicVariant): any {
    return {
      ...extraProperties(value, ["type", "format", "placeholders"]),
      ...pickProperties(DynamicLabelSerializer.serialize(value), [
        "format",
        "placeholders",
      ]),
      type: value.type ?? "dynamic",
    };
  },
};
