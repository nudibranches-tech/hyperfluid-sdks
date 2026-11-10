// this file is @generated
import { decodeString } from "../decode.js";

export const EnforcementStatus = {
  PendingGrace: "pending_grace",
  Active: "active",
  DryRun: "dry_run",
  Suppressed: "suppressed",
  Released: "released",
} as const;
export type EnforcementStatus =
  (typeof EnforcementStatus)[keyof typeof EnforcementStatus];

/** Converts `EnforcementStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const EnforcementStatusSerializer = {
  parse(json: any, path = "$"): EnforcementStatus {
    return decodeString(json, path) as EnforcementStatus;
  },

  serialize(value: EnforcementStatus | (string & {})): any {
    return value;
  },
};
