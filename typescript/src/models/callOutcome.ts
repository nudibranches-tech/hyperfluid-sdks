// this file is @generated
import { decodeString } from "../decode.js";
/** How a call ended. */
export const CallOutcome = {
  Succeeded: "succeeded",
  Failed: "failed",
  Refused: "refused",
  Unknown: "unknown",
} as const;
export type CallOutcome = (typeof CallOutcome)[keyof typeof CallOutcome];

/** Converts `CallOutcome` values from (`parse`) and to (`serialize`) their JSON form. */
export const CallOutcomeSerializer = {
  parse(json: any, path = "$"): CallOutcome {
    return decodeString(json, path) as CallOutcome;
  },

  serialize(value: CallOutcome | (string & {})): any {
    return value;
  },
};
