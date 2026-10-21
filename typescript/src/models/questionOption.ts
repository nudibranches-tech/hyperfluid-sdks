// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** One selectable choice of a question. */
export interface QuestionOption {
  /** Explanation of what choosing this option means. */
  description: string;
  /** Display text (short, 1–5 words). */
  label: string;
}

/** Converts `QuestionOption` values from (`parse`) and to (`serialize`) their JSON form. */
export const QuestionOptionSerializer = {
  parse(json: any, path = "$"): QuestionOption {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["description", "label"]),
      description: decodeString(json["description"], path, "description"),
      label: decodeString(json["label"], path, "label"),
    };
  },

  serialize(value: QuestionOption): any {
    return {
      ...extraProperties(value, ["description", "label"]),
      description: value.description,
      label: value.label,
    };
  },
};
