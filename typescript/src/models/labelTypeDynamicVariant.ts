// this file is @generated
import { extraProperties, pickProperties } from "../json.js";
import { type DynamicLabel, DynamicLabelSerializer } from "./dynamicLabel.js";
/** Dynamic label - category path with extracted placeholders */
export interface LabelTypeDynamicVariant extends DynamicLabel {
  type: "dynamic";
}

/** Converts `LabelTypeDynamicVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const LabelTypeDynamicVariantSerializer = {
  parse(json: any): LabelTypeDynamicVariant {
    return {
      ...extraProperties(json, ["type", "format", "placeholders"]),
      ...pickProperties(DynamicLabelSerializer.parse(json), ["format", "placeholders"]),
      type: json["type"] ?? "dynamic",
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
