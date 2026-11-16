// this file is @generated
import { decodeString } from "../decode.js";
/** What the console, or the pod, found out about the credential. */
export const ScmCredentialState = {
  Valid: "valid",
  ExpiringSoon: "expiring_soon",
  Expired: "expired",
  Rejected: "rejected",
  InsufficientScope: "insufficient_scope",
  Restricted: "restricted",
  Unreachable: "unreachable",
  RateLimited: "rate_limited",
  Missing: "missing",
  NotCheckable: "not_checkable",
} as const;
export type ScmCredentialState =
  (typeof ScmCredentialState)[keyof typeof ScmCredentialState];

/** Converts `ScmCredentialState` values from (`parse`) and to (`serialize`) their JSON form. */
export const ScmCredentialStateSerializer = {
  parse(json: any, path = "$"): ScmCredentialState {
    return decodeString(json, path) as ScmCredentialState;
  },

  serialize(value: ScmCredentialState | (string & {})): any {
    return value;
  },
};
