// this file is @generated
import { decodeString } from "../decode.js";
/** Where the caller's temporary password stands. */
export const TemporaryPasswordState = {
  None: "none",
  Pending: "pending",
  Ready: "ready",
  Expired: "expired",
} as const;
export type TemporaryPasswordState =
  (typeof TemporaryPasswordState)[keyof typeof TemporaryPasswordState];

/** Converts `TemporaryPasswordState` values from (`parse`) and to (`serialize`) their JSON form. */
export const TemporaryPasswordStateSerializer = {
  parse(json: any, path = "$"): TemporaryPasswordState {
    return decodeString(json, path) as TemporaryPasswordState;
  },

  serialize(value: TemporaryPasswordState | (string & {})): any {
    return value;
  },
};
