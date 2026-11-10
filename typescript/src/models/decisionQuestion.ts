// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type QuestionKind, QuestionKindSerializer } from "./questionKind.js";

export interface DecisionQuestion {
  /** Optional caller id, echoed back. Unique within a request, 1..=64 chars. */
  id?: string | null | undefined;
  /** `choice` only (2..=26, unique, 1..=128 chars each). Must be empty for `noul`/`score`. */
  options?: string[] | undefined;
  question: string;
  type: QuestionKind;
}

/** Converts `DecisionQuestion` values from (`parse`) and to (`serialize`) their JSON form. */
export const DecisionQuestionSerializer = {
  parse(json: any, path = "$"): DecisionQuestion {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["id", "options", "question", "type"]),
      id: json["id"] != null ? decodeString(json["id"], path, "id") : json["id"],
      options:
        json["options"] != null
          ? decodeList(
              json["options"],
              path,
              "options",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      question: decodeString(json["question"], path, "question"),
      type: QuestionKindSerializer.parse(json["type"], decodePath(path, "type")),
    };
  },

  serialize(value: DecisionQuestion): any {
    return {
      ...extraProperties(value, ["id", "options", "question", "type"]),
      id: value.id,
      options: value.options,
      question: value.question,
      type: QuestionKindSerializer.serialize(value.type),
    };
  },
};
