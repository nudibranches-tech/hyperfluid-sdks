// this file is @generated
import { decodeString } from "../decode.js";

export const QuestionKind = {
  Choice: "choice",
  Noul: "noul",
  Score: "score",
} as const;
export type QuestionKind = (typeof QuestionKind)[keyof typeof QuestionKind];

/** Converts `QuestionKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const QuestionKindSerializer = {
  parse(json: any, path = "$"): QuestionKind {
    return decodeString(json, path) as QuestionKind;
  },

  serialize(value: QuestionKind | (string & {})): any {
    return value;
  },
};
