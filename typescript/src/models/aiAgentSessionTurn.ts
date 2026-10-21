// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodeString } from "../decode.js";
/** One message of a transcript. */
export interface AiAgentSessionTurn {
  content: string;
  createdAt: Date;
  /** `user` or `assistant`. */
  role: string;
}

/** Converts `AiAgentSessionTurn` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiAgentSessionTurnSerializer = {
  parse(json: any, path = "$"): AiAgentSessionTurn {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["content", "created_at", "role"]),
      content: decodeString(json["content"], path, "content"),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      role: decodeString(json["role"], path, "role"),
    };
  },

  serialize(value: AiAgentSessionTurn): any {
    return {
      ...extraProperties(value, ["content", "createdAt", "role"]),
      content: value.content,
      created_at: value.createdAt,
      role: value.role,
    };
  },
};
