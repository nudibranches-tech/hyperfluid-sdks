// this file is @generated
import { decodeString } from "../decode.js";
/** Where a session without a console id stands. */
export const CodeUnregisteredState = {
  Pending: "pending",
  Blocked: "blocked",
  Refused: "refused",
} as const;
export type CodeUnregisteredState =
  (typeof CodeUnregisteredState)[keyof typeof CodeUnregisteredState];

/** Converts `CodeUnregisteredState` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeUnregisteredStateSerializer = {
  parse(json: any, path = "$"): CodeUnregisteredState {
    return decodeString(json, path) as CodeUnregisteredState;
  },

  serialize(value: CodeUnregisteredState | (string & {})): any {
    return value;
  },
};
