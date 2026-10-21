// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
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
  parse(json: any, path = "$"): QuestionInfo {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["custom", "header", "multiple", "options", "question"]),
      custom: decodeBoolean(json["custom"], path, "custom"),
      header: decodeString(json["header"], path, "header"),
      multiple: decodeBoolean(json["multiple"], path, "multiple"),
      options: decodeList(
        json["options"],
        path,
        "options",
        (item: any, p: string, i: number) =>
          QuestionOptionSerializer.parse(item, decodePath(p, i))
      ),
      question: decodeString(json["question"], path, "question"),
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
