// this file is @generated
import { decodeString } from "../decode.js";
/** One step of a long action, in the order the work takes them. */
export const ProgressStep = {
  Checking: "checking",
  Team: "team",
  Repository: "repository",
  StartingFiles: "starting_files",
  FirstVersion: "first_version",
  Plan: "plan",
  Builder: "builder",
} as const;
export type ProgressStep = (typeof ProgressStep)[keyof typeof ProgressStep];

/** Converts `ProgressStep` values from (`parse`) and to (`serialize`) their JSON form. */
export const ProgressStepSerializer = {
  parse(json: any, path = "$"): ProgressStep {
    return decodeString(json, path) as ProgressStep;
  },

  serialize(value: ProgressStep | (string & {})): any {
    return value;
  },
};
