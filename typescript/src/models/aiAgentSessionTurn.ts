// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
/** One message of a transcript. */
export interface AiAgentSessionTurn {
  content: string;
  createdAt: Date;
  /** `user` or `assistant`. */
  role: string;
}

/** Converts `AiAgentSessionTurn` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiAgentSessionTurnSerializer = {
  parse(json: any): AiAgentSessionTurn {
    return {
      ...extraProperties(json, ["content", "created_at", "role"]),
      content: json["content"],
      createdAt: parseDateTime(json["created_at"]),
      role: json["role"],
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
