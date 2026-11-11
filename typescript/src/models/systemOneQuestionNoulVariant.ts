// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type NoulCriteria, NoulCriteriaSerializer } from "./noulCriteria.js";

export interface SystemOneQuestionNoulVariant {
  criteria?: NoulCriteria | null | undefined;
  instructions?: unknown | undefined;
  type: "noul";
}

/** Converts `SystemOneQuestionNoulVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const SystemOneQuestionNoulVariantSerializer = {
  parse(json: any, path = "$"): SystemOneQuestionNoulVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["criteria", "instructions", "type"]),
      criteria:
        json["criteria"] != null
          ? NoulCriteriaSerializer.parse(json["criteria"], decodePath(path, "criteria"))
          : json["criteria"],
      instructions: json["instructions"],
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "noul")
          : "noul",
    };
  },

  serialize(value: SystemOneQuestionNoulVariant): any {
    return {
      ...extraProperties(value, ["criteria", "instructions", "type"]),
      criteria:
        value.criteria != null
          ? NoulCriteriaSerializer.serialize(value.criteria)
          : value.criteria,
      instructions: value.instructions,
      type: value.type ?? "noul",
    };
  },
};
