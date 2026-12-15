// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type DraftSpec, DraftSpecSerializer } from "./draftSpec.js";
/** "Is the barcode scanner supported?", asked in the workshop. */
export interface DraftQuestionRequest {
  current?: DraftSpec | null | undefined;
  /** Their question (at most 1000 characters). */
  question: string;
  /** What the person needs, in their words (at most 4000 characters). */
  sentence: string;
}

/** Converts `DraftQuestionRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const DraftQuestionRequestSerializer = {
  parse(json: any, path = "$"): DraftQuestionRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["current", "question", "sentence"]),
      current:
        json["current"] != null
          ? DraftSpecSerializer.parse(json["current"], decodePath(path, "current"))
          : json["current"],
      question: decodeString(json["question"], path, "question"),
      sentence: decodeString(json["sentence"], path, "sentence"),
    };
  },

  serialize(value: DraftQuestionRequest): any {
    return {
      ...extraProperties(value, ["current", "question", "sentence"]),
      current:
        value.current != null
          ? DraftSpecSerializer.serialize(value.current)
          : value.current,
      question: value.question,
      sentence: value.sentence,
    };
  },
};
