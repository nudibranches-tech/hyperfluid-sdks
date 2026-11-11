// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";

export interface SystemOneQuestionScoreVariant {
  /** Rubric levels, lowest first: a level's position is its score. */
  criteria?: unknown[] | undefined;
  instructions?: unknown | undefined;
  type: "score";
}

/** Converts `SystemOneQuestionScoreVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const SystemOneQuestionScoreVariantSerializer = {
  parse(json: any, path = "$"): SystemOneQuestionScoreVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["criteria", "instructions", "type"]),
      criteria:
        json["criteria"] != null
          ? decodeList(json["criteria"], path, "criteria", (item: any) => item)
          : undefined,
      instructions: json["instructions"],
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "score")
          : "score",
    };
  },

  serialize(value: SystemOneQuestionScoreVariant): any {
    return {
      ...extraProperties(value, ["criteria", "instructions", "type"]),
      criteria: value.criteria,
      instructions: value.instructions,
      type: value.type ?? "score",
    };
  },
};
