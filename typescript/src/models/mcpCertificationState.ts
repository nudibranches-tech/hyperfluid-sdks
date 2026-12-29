// this file is @generated
import { decodeString } from "../decode.js";

export const McpCertificationState = {
  Valid: "valid",
  EndsSoon: "ends_soon",
  Expired: "expired",
} as const;
export type McpCertificationState =
  (typeof McpCertificationState)[keyof typeof McpCertificationState];

/** Converts `McpCertificationState` values from (`parse`) and to (`serialize`) their JSON form. */
export const McpCertificationStateSerializer = {
  parse(json: any, path = "$"): McpCertificationState {
    return decodeString(json, path) as McpCertificationState;
  },

  serialize(value: McpCertificationState | (string & {})): any {
    return value;
  },
};
