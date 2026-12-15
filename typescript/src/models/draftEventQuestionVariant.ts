// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/**
 * A question the Assistant asks before it guesses (a first draft only, at most five): the
 * person picks one of the `choices` or says something else, and the answers refine the draft.
 */
export interface DraftEventQuestionVariant {
  choices: string[];
  id: string;
  text: string;
  type: "question";
}

/** Converts `DraftEventQuestionVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const DraftEventQuestionVariantSerializer = {
  parse(json: any, path = "$"): DraftEventQuestionVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["choices", "id", "text", "type"]),
      choices: decodeList(
        json["choices"],
        path,
        "choices",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      id: decodeString(json["id"], path, "id"),
      text: decodeString(json["text"], path, "text"),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "question")
          : "question",
    };
  },

  serialize(value: DraftEventQuestionVariant): any {
    return {
      ...extraProperties(value, ["choices", "id", "text", "type"]),
      choices: value.choices,
      id: value.id,
      text: value.text,
      type: value.type ?? "question",
    };
  },
};
