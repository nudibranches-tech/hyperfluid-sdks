// this file is @generated
import { decodeString } from "../decode.js";

export const Verdict = {
  Confirmed: "confirmed",
  NeedsValidation: "needs_validation",
  Rejected: "rejected",
} as const;
export type Verdict = (typeof Verdict)[keyof typeof Verdict];

/** Converts `Verdict` values from (`parse`) and to (`serialize`) their JSON form. */
export const VerdictSerializer = {
  parse(json: any, path = "$"): Verdict {
    return decodeString(json, path) as Verdict;
  },

  serialize(value: Verdict | (string & {})): any {
    return value;
  },
};
