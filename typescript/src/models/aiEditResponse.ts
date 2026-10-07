// this file is @generated
import { extraProperties } from "../json.js";

export interface AiEditResponse {
  /** The rewritten selection — what the editor diffs against the original. */
  editedCode: string;
  /** The model that produced it. */
  model: string;
}

/** Converts `AiEditResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiEditResponseSerializer = {
  parse(json: any): AiEditResponse {
    return {
      ...extraProperties(json, ["edited_code", "model"]),
      editedCode: json["edited_code"],
      model: json["model"],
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
