// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface CodeEditQueuedMessageRequest {
  /** The new text; it replaces the old one whole. */
  content: string;
}

/** Converts `CodeEditQueuedMessageRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeEditQueuedMessageRequestSerializer = {
  parse(json: any, path = "$"): CodeEditQueuedMessageRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["content"]),
      content: decodeString(json["content"], path, "content"),
    };
  },

  serialize(value: CodeEditQueuedMessageRequest): any {
    return {
      ...extraProperties(value, ["content"]),
      content: value.content,
    };
  },
};
