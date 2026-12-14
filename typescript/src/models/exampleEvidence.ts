// this file is @generated
import { decodeString } from "../decode.js";
/**
 * An Example's state over all its evidence (tests and Staging checks) at a Spec version:
 * Passing when the latest evidence passed and none failed, Failing when any failed, Not tested
 * when nothing ran it.
 */
export const ExampleEvidence = {
  Passing: "passing",
  Failing: "failing",
  NotTested: "not_tested",
} as const;
export type ExampleEvidence = (typeof ExampleEvidence)[keyof typeof ExampleEvidence];

/** Converts `ExampleEvidence` values from (`parse`) and to (`serialize`) their JSON form. */
export const ExampleEvidenceSerializer = {
  parse(json: any, path = "$"): ExampleEvidence {
    return decodeString(json, path) as ExampleEvidence;
  },

  serialize(value: ExampleEvidence | (string & {})): any {
    return value;
  },
};
