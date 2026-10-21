// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface AiEditResponse {
  /** The rewritten selection — what the editor diffs against the original. */
  editedCode: string;
  /** The model that produced it. */
  model: string;
}

/** Converts `AiEditResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiEditResponseSerializer = {
  parse(json: any, path = "$"): AiEditResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["edited_code", "model"]),
      editedCode: decodeString(json["edited_code"], path, "edited_code"),
      model: decodeString(json["model"], path, "model"),
    };
  },

  serialize(value: AiEditResponse): any {
    return {
      ...extraProperties(value, ["editedCode", "model"]),
      edited_code: value.editedCode,
      model: value.model,
    };
  },
};
