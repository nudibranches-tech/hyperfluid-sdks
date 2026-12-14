// this file is @generated
import { decodeString } from "../decode.js";

export const Outcome = {
  Passed: "passed",
  Failed: "failed",
  Error: "error",
} as const;
export type Outcome = (typeof Outcome)[keyof typeof Outcome];

/** Converts `Outcome` values from (`parse`) and to (`serialize`) their JSON form. */
export const OutcomeSerializer = {
  parse(json: any, path = "$"): Outcome {
    return decodeString(json, path) as Outcome;
  },

  serialize(value: Outcome | (string & {})): any {
    return value;
  },
};
