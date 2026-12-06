// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Why a step failed, as far as the model and the UI may know.
 *
 * There is no `not_found`, `out_of_scope` or `forbidden`: they are one code,
 * `unavailable`, so the agent cannot tell a missing id from a denied one
 * (ADR-0080 H5). The detail stays in the server logs and the audit trail.
 */
export const ToolErrorCode = {
  Unavailable: "unavailable",
  InvalidArgs: "invalid_args",
  BackendBusy: "backend_busy",
  Timeout: "timeout",
} as const;
export type ToolErrorCode = (typeof ToolErrorCode)[keyof typeof ToolErrorCode];

/** Converts `ToolErrorCode` values from (`parse`) and to (`serialize`) their JSON form. */
export const ToolErrorCodeSerializer = {
  parse(json: any, path = "$"): ToolErrorCode {
    return decodeString(json, path) as ToolErrorCode;
  },

  serialize(value: ToolErrorCode | (string & {})): any {
    return value;
  },
};
