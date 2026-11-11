// this file is @generated
import { extraProperties } from "../json.js";
import { decodeMap, decodeObject, decodeString } from "../decode.js";

export interface SystemOneQuestionChoiceVariant {
  /** Choice name → description of when it applies (`null`: the name alone). */
  criteria?: { [key: string]: unknown } | undefined;
  instructions?: unknown | undefined;
  type: "choice";
}

/** Converts `SystemOneQuestionChoiceVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const SystemOneQuestionChoiceVariantSerializer = {
  parse(json: any, path = "$"): SystemOneQuestionChoiceVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["criteria", "instructions", "type"]),
      criteria:
        json["criteria"] != null
          ? decodeMap(json["criteria"], path, "criteria", (entry: any) => entry)
          : undefined,
      instructions: json["instructions"],
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "choice")
          : "choice",
    };
  },

  serialize(value: SystemOneQuestionChoiceVariant): any {
    return {
      ...extraProperties(value, ["criteria", "instructions", "type"]),
      criteria: value.criteria,
      instructions: value.instructions,
      type: value.type ?? "choice",
    };
  },
};
