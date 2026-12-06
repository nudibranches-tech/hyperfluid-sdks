// this file is @generated
import { decodeString } from "../decode.js";

export const RunOutcome = {
  Found: "found",
  Inconclusive: "inconclusive",
  Stopped: "stopped",
  OutOfCredits: "out_of_credits",
  SpendCeiling: "spend_ceiling",
  ModelNotAllowed: "model_not_allowed",
  PolicyDisabled: "policy_disabled",
  PermissionRevoked: "permission_revoked",
  Interrupted: "interrupted",
  Failed: "failed",
} as const;
export type RunOutcome = (typeof RunOutcome)[keyof typeof RunOutcome];

/** Converts `RunOutcome` values from (`parse`) and to (`serialize`) their JSON form. */
export const RunOutcomeSerializer = {
  parse(json: any, path = "$"): RunOutcome {
    return decodeString(json, path) as RunOutcome;
  },

  serialize(value: RunOutcome | (string & {})): any {
    return value;
  },
};
