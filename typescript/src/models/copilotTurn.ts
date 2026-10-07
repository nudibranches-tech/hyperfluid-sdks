// this file is @generated
import { extraProperties } from "../json.js";
/**
 * One prior exchange, replayed to the model so iteration has context
 * ("add the same for 2025") without the client resending full widgets
 * (issue #2955).
 */
export interface CopilotTurn {
  content: string;
  /** "user" or "assistant". */
  role: string;
}

/** Converts `CopilotTurn` values from (`parse`) and to (`serialize`) their JSON form. */
export const CopilotTurnSerializer = {
  parse(json: any): CopilotTurn {
    return {
      ...extraProperties(json, ["content", "role"]),
      content: json["content"],
      role: json["role"],
    };
  },

  serialize(value: CopilotTurn): any {
    return {
      ...extraProperties(value, ["content", "role"]),
      content: value.content,
      role: value.role,
    };
  },
};
