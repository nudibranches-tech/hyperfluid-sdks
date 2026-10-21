// this file is @generated
import { decodeString } from "../decode.js";
/** Rolled-up CI status for a PR, derived from GitHub's `statusCheckRollup`. */
export const PrChecks = {
  None: "none",
  Pending: "pending",
  Success: "success",
  Failure: "failure",
} as const;
export type PrChecks = (typeof PrChecks)[keyof typeof PrChecks] | (string & {});

/** Converts `PrChecks` values from (`parse`) and to (`serialize`) their JSON form. */
export const PrChecksSerializer = {
  parse(json: any, path = "$"): PrChecks {
    return decodeString(json, path);
  },

  serialize(value: PrChecks): any {
    return value;
  },
};
