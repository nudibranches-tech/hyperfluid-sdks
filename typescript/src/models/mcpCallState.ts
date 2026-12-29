// this file is @generated
import { decodeString } from "../decode.js";

export const McpCallState = {
  Succeeded: "succeeded",
  Failed: "failed",
  Refused: "refused",
  Unknown: "unknown",
  Pending: "pending",
} as const;
export type McpCallState = (typeof McpCallState)[keyof typeof McpCallState];

/** Converts `McpCallState` values from (`parse`) and to (`serialize`) their JSON form. */
export const McpCallStateSerializer = {
  parse(json: any, path = "$"): McpCallState {
    return decodeString(json, path) as McpCallState;
  },

  serialize(value: McpCallState | (string & {})): any {
    return value;
  },
};
