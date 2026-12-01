// this file is @generated
import { decodeString } from "../decode.js";
/** Why a queued message is not sent yet. */
export const CodeQueueWait = {
  Environment: "environment",
  TurnEnd: "turn_end",
} as const;
export type CodeQueueWait = (typeof CodeQueueWait)[keyof typeof CodeQueueWait];

/** Converts `CodeQueueWait` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeQueueWaitSerializer = {
  parse(json: any, path = "$"): CodeQueueWait {
    return decodeString(json, path) as CodeQueueWait;
  },

  serialize(value: CodeQueueWait | (string & {})): any {
    return value;
  },
};
