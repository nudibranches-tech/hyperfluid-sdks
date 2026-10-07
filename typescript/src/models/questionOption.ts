// this file is @generated
import { extraProperties } from "../json.js";
/** One selectable choice of a question. */
export interface QuestionOption {
  /** Explanation of what choosing this option means. */
  description: string;
  /** Display text (short, 1–5 words). */
  label: string;
}

/** Converts `QuestionOption` values from (`parse`) and to (`serialize`) their JSON form. */
export const QuestionOptionSerializer = {
  parse(json: any): QuestionOption {
    return {
      ...extraProperties(json, ["description", "label"]),
      description: json["description"],
      label: json["label"],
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
