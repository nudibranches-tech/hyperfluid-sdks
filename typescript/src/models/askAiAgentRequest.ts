// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface AskAiAgentRequest {
  /** Natural-language question for the agent. */
  question: string;
  /**
   * Conversation this question belongs to, so the agent can answer with the
   * history of the exchange rather than treating every message as the first.
   */
  sessionId?: string | null | undefined;
}

/** Converts `AskAiAgentRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const AskAiAgentRequestSerializer = {
  parse(json: any, path = "$"): AskAiAgentRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["question", "session_id"]),
      question: decodeString(json["question"], path, "question"),
      sessionId:
        json["session_id"] != null
          ? decodeString(json["session_id"], path, "session_id")
          : json["session_id"],
    };
  },

  serialize(value: AskAiAgentRequest): any {
    return {
      ...extraProperties(value, ["question", "sessionId"]),
      question: value.question,
      session_id: value.sessionId,
    };
  },
};
