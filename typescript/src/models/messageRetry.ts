// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/**
 * A provider call failed and the engine tries again. It sits on a message
 * that is still streaming.
 */
export interface MessageRetry {
  /** ISO-8601 time of the attempt, empty when unknown. */
  at: string;
  /** The attempt about to run, starting at 2. */
  attempt: number;
  /** What the failed attempt reported. */
  error: string;
}

/** Converts `MessageRetry` values from (`parse`) and to (`serialize`) their JSON form. */
export const MessageRetrySerializer = {
  parse(json: any, path = "$"): MessageRetry {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["at", "attempt", "error"]),
      at: decodeString(json["at"], path, "at"),
      attempt: decodeInteger(json["attempt"], path, "attempt"),
      error: decodeString(json["error"], path, "error"),
    };
  },

  serialize(value: MessageRetry): any {
    return {
      ...extraProperties(value, ["at", "attempt", "error"]),
      at: value.at,
      attempt: value.attempt,
      error: value.error,
    };
  },
};
