// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface AskAiAgentResponse {
  /** The agent's answer, plain text. */
  answer: string;
  /**
   * The conversation this answer belongs to — either the id the caller sent, or
   * a freshly minted one. Echoed so a client that did not supply one still ends
   * up with a conversation it can continue, and so the id format has a single
   * authority rather than every caller inventing its own.
   */
  sessionId: string;
}

/** Converts `AskAiAgentResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const AskAiAgentResponseSerializer = {
  parse(json: any, path = "$"): AskAiAgentResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["answer", "session_id"]),
      answer: decodeString(json["answer"], path, "answer"),
      sessionId: decodeString(json["session_id"], path, "session_id"),
    };
  },

  serialize(value: AskAiAgentResponse): any {
    return {
      ...extraProperties(value, ["answer", "sessionId"]),
      answer: value.answer,
      session_id: value.sessionId,
    };
  },
};
