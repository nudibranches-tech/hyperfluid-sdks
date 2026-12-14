// this file is @generated
import { decodeString } from "../decode.js";
/** Why an app is not awake yet. */
export const WakeWait = {
  ServerError: "server_error",
  NoAnswer: "no_answer",
  Unreachable: "unreachable",
  NoAddress: "no_address",
  Unreadable: "unreadable",
} as const;
export type WakeWait = (typeof WakeWait)[keyof typeof WakeWait];

/** Converts `WakeWait` values from (`parse`) and to (`serialize`) their JSON form. */
export const WakeWaitSerializer = {
  parse(json: any, path = "$"): WakeWait {
    return decodeString(json, path) as WakeWait;
  },

  serialize(value: WakeWait | (string & {})): any {
    return value;
  },
};
