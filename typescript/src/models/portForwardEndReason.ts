// this file is @generated
import { decodeString } from "../decode.js";
/** Why a port-forward session ended. */
export const PortForwardEndReason = {
  Client: "client",
  Upstream: "upstream",
  TokenExpired: "token_expired",
  AccessRevoked: "access_revoked",
  Quarantined: "quarantined",
  TargetGone: "target_gone",
  Idle: "idle",
  MaxDuration: "max_duration",
  Shutdown: "shutdown",
  DialFailed: "dial_failed",
  Lost: "lost",
  Error: "error",
} as const;
export type PortForwardEndReason =
  (typeof PortForwardEndReason)[keyof typeof PortForwardEndReason];

/** Converts `PortForwardEndReason` values from (`parse`) and to (`serialize`) their JSON form. */
export const PortForwardEndReasonSerializer = {
  parse(json: any, path = "$"): PortForwardEndReason {
    return decodeString(json, path) as PortForwardEndReason;
  },

  serialize(value: PortForwardEndReason | (string & {})): any {
    return value;
  },
};
