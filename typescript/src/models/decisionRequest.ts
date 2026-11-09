// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type DecisionQuestion, DecisionQuestionSerializer } from "./decisionQuestion.js";

export interface DecisionRequest {
  /** Org-scoped surface only; ignored on per-model routes. */
  model?: string | null | undefined;
  questions: DecisionQuestion[];
  state: string;
}

/** Converts `DecisionRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const DecisionRequestSerializer = {
  parse(json: any, path = "$"): DecisionRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["model", "questions", "state"]),
      model:
        json["model"] != null
          ? decodeString(json["model"], path, "model")
          : json["model"],
      questions: decodeList(
        json["questions"],
        path,
        "questions",
        (item: any, p: string, i: number) =>
          DecisionQuestionSerializer.parse(item, decodePath(p, i))
      ),
      state: decodeString(json["state"], path, "state"),
    };
  },

  serialize(value: DecisionRequest): any {
    return {
      ...extraProperties(value, ["model", "questions", "state"]),
      model: value.model,
      questions: value.questions.map((item: any) =>
        DecisionQuestionSerializer.serialize(item)
      ),
      state: value.state,
    };
  },
};
