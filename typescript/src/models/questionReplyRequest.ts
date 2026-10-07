// this file is @generated
import { extraProperties } from "../json.js";

export interface QuestionReplyRequest {
  /**
   * User answers in the order of the request's questions. Each answer is
   * the list of selected option labels (or one custom free-text answer);
   * a single-select question sends a one-element list.
   */
  answers: string[][];
}

/** Converts `QuestionReplyRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const QuestionReplyRequestSerializer = {
  parse(json: any): QuestionReplyRequest {
    return {
      ...extraProperties(json, ["answers"]),
      answers: json["answers"],
    };
  },

  serialize(value: QuestionReplyRequest): any {
    return {
      ...extraProperties(value, ["answers"]),
      answers: value.answers,
    };
  },
};
