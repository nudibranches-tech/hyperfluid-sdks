// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";
/**
 * What the agent may spend answering one question. Both unset means the
 * runtime derives them from the serving's advertised context window.
 */
export interface AiAgentBudgetsDto {
  /** Completion tokens per turn. */
  maxCompletionTokens?: number | null | undefined;
  /** Tool-call round-trips per question (runtime default 10). */
  maxTurns?: number | null | undefined;
}

/** Converts `AiAgentBudgetsDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiAgentBudgetsDtoSerializer = {
  parse(json: any, path = "$"): AiAgentBudgetsDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["max_completion_tokens", "max_turns"]),
      maxCompletionTokens:
        json["max_completion_tokens"] != null
          ? decodeInteger(json["max_completion_tokens"], path, "max_completion_tokens")
          : json["max_completion_tokens"],
      maxTurns:
        json["max_turns"] != null
          ? decodeInteger(json["max_turns"], path, "max_turns")
          : json["max_turns"],
    };
  },

  serialize(value: AiAgentBudgetsDto): any {
    return {
      ...extraProperties(value, ["maxCompletionTokens", "maxTurns"]),
      max_completion_tokens: value.maxCompletionTokens,
      max_turns: value.maxTurns,
    };
  },
};
