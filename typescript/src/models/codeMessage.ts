// this file is @generated
import { extraProperties, pickProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import {
  type CodeMessageAuthor,
  CodeMessageAuthorSerializer,
} from "./codeMessageAuthor.js";
import {
  type NormalizedMessage,
  NormalizedMessageSerializer,
} from "./normalizedMessage.js";
/**
 * A message of the session's conversation: opencode's, normalized, plus who
 * sent it. `author` is absent on assistant messages and on user messages the
 * console did not send (a slash command, a terminal client).
 */
export interface CodeMessage extends NormalizedMessage {
  author?: CodeMessageAuthor | null | undefined;
}

/** Converts `CodeMessage` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeMessageSerializer = {
  parse(json: any, path = "$"): CodeMessage {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "author",
        "completed",
        "completed_at",
        "content",
        "cost",
        "created_at",
        "error",
        "id",
        "interrupted",
        "parts",
        "retry",
        "role",
        "session_id",
        "tokens",
      ]),
      ...pickProperties(NormalizedMessageSerializer.parse(json, path), [
        "completed",
        "completedAt",
        "content",
        "cost",
        "createdAt",
        "error",
        "id",
        "interrupted",
        "parts",
        "retry",
        "role",
        "sessionId",
        "tokens",
      ]),
      author:
        json["author"] != null
          ? CodeMessageAuthorSerializer.parse(json["author"], decodePath(path, "author"))
          : json["author"],
    };
  },

  serialize(value: CodeMessage): any {
    return {
      ...extraProperties(value, [
        "author",
        "completed",
        "completedAt",
        "content",
        "cost",
        "createdAt",
        "error",
        "id",
        "interrupted",
        "parts",
        "retry",
        "role",
        "sessionId",
        "tokens",
      ]),
      ...pickProperties(NormalizedMessageSerializer.serialize(value), [
        "completed",
        "completed_at",
        "content",
        "cost",
        "created_at",
        "error",
        "id",
        "interrupted",
        "parts",
        "retry",
        "role",
        "session_id",
        "tokens",
      ]),
      author:
        value.author != null
          ? CodeMessageAuthorSerializer.serialize(value.author)
          : value.author,
    };
  },
};
