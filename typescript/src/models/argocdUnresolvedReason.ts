// this file is @generated
import { decodeString } from "../decode.js";

export const ArgocdUnresolvedReason = {
  NotConnected: "not_connected",
  NotFound: "not_found",
  OutsideEnvironment: "outside_environment",
  Unreachable: "unreachable",
  TokenRejected: "token_rejected",
  Busy: "busy",
  Timeout: "timeout",
} as const;
export type ArgocdUnresolvedReason =
  (typeof ArgocdUnresolvedReason)[keyof typeof ArgocdUnresolvedReason];

/** Converts `ArgocdUnresolvedReason` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdUnresolvedReasonSerializer = {
  parse(json: any, path = "$"): ArgocdUnresolvedReason {
    return decodeString(json, path) as ArgocdUnresolvedReason;
  },

  serialize(value: ArgocdUnresolvedReason | (string & {})): any {
    return value;
  },
};
