// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** The member who sent a user message. */
export interface CodeMessageAuthor {
  displayName: string;
  userId: string;
}

/** Converts `CodeMessageAuthor` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeMessageAuthorSerializer = {
  parse(json: any, path = "$"): CodeMessageAuthor {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["display_name", "user_id"]),
      displayName: decodeString(json["display_name"], path, "display_name"),
      userId: decodeString(json["user_id"], path, "user_id"),
    };
  },

  serialize(value: CodeMessageAuthor): any {
    return {
      ...extraProperties(value, ["displayName", "userId"]),
      display_name: value.displayName,
      user_id: value.userId,
    };
  },
};
