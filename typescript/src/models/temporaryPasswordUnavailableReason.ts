// this file is @generated
import { decodeString } from "../decode.js";
/** Why the caller cannot ask for a temporary password now. */
export const TemporaryPasswordUnavailableReason = {
  IdentityLoginUnavailable: "identity_login_unavailable",
  RuleForbids: "rule_forbids",
  Pooler: "pooler",
  RoleConflict: "role_conflict",
  Frozen: "frozen",
  NotReady: "not_ready",
} as const;
export type TemporaryPasswordUnavailableReason =
  (typeof TemporaryPasswordUnavailableReason)[keyof typeof TemporaryPasswordUnavailableReason];

/** Converts `TemporaryPasswordUnavailableReason` values from (`parse`) and to (`serialize`) their JSON form. */
export const TemporaryPasswordUnavailableReasonSerializer = {
  parse(json: any, path = "$"): TemporaryPasswordUnavailableReason {
    return decodeString(json, path) as TemporaryPasswordUnavailableReason;
  },

  serialize(value: TemporaryPasswordUnavailableReason | (string & {})): any {
    return value;
  },
};
