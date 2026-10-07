// this file is @generated
import { extraProperties } from "../json.js";
import { type QuestionOption, QuestionOptionSerializer } from "./questionOption.js";
/** One question inside a pending question request. */
export interface QuestionInfo {
  /**
   * True when a free-text custom answer is allowed (opencode defaults to
   * allowing it when the field is absent).
   */
  custom: boolean;
  /** Very short label (chip/tag) for the question. */
  header: string;
  /** True when several options may be selected. */
  multiple: boolean;
  /** The available choices. */
  options: QuestionOption[];
  /** The complete question to ask the user. */
  question: string;
}

/** Converts `QuestionInfo` values from (`parse`) and to (`serialize`) their JSON form. */
export const QuestionInfoSerializer = {
  parse(json: any): QuestionInfo {
    return {
      ...extraProperties(json, ["custom", "header", "multiple", "options", "question"]),
      custom: json["custom"],
      header: json["header"],
      multiple: json["multiple"],
      options: json["options"].map((item: any) => QuestionOptionSerializer.parse(item)),
      question: json["question"],
    };
  },

  serialize(value: QuestionInfo): any {
    return {
      ...extraProperties(value, ["custom", "header", "multiple", "options", "question"]),
      custom: value.custom,
      header: value.header,
      multiple: value.multiple,
      options: value.options.map((item: any) => QuestionOptionSerializer.serialize(item)),
      question: value.question,
    };
  },
};
