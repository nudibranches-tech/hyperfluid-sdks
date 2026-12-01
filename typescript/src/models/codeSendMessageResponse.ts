// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject } from "../decode.js";

export interface CodeSendMessageResponse {
  /**
   * The message is pending in the session's queue, not in the transcript
   * yet: the agent is running a turn and reads it at its next step, or it
   * waits for the end of the turn (a slash command, a change of model or
   * agent) or for the sandbox (asleep or starting; the request also woke
   * it).
   */
  queued: boolean;
}

/** Converts `CodeSendMessageResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeSendMessageResponseSerializer = {
  parse(json: any, path = "$"): CodeSendMessageResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["queued"]),
      queued: decodeBoolean(json["queued"], path, "queued"),
    };
  },

  serialize(value: CodeSendMessageResponse): any {
    return {
      ...extraProperties(value, ["queued"]),
      queued: value.queued,
    };
  },
};
