// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** An answer to a question the Assistant asked, or (without `question`) something the person added. */
export interface DraftAnswer {
  answer: string;
  /** The question as it was asked; absent for something the person added on their own. */
  question?: string | null | undefined;
}

/** Converts `DraftAnswer` values from (`parse`) and to (`serialize`) their JSON form. */
export const DraftAnswerSerializer = {
  parse(json: any, path = "$"): DraftAnswer {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["answer", "question"]),
      answer: decodeString(json["answer"], path, "answer"),
      question:
        json["question"] != null
          ? decodeString(json["question"], path, "question")
          : json["question"],
    };
  },

  serialize(value: DraftAnswer): any {
    return {
      ...extraProperties(value, ["answer", "question"]),
      answer: value.answer,
      question: value.question,
    };
  },
};
