// this file is @generated
import { decodeString } from "../decode.js";

export const BuildTestState = {
  Passed: "passed",
  Failed: "failed",
  Skipped: "skipped",
} as const;
export type BuildTestState = (typeof BuildTestState)[keyof typeof BuildTestState];

/** Converts `BuildTestState` values from (`parse`) and to (`serialize`) their JSON form. */
export const BuildTestStateSerializer = {
  parse(json: any, path = "$"): BuildTestState {
    return decodeString(json, path) as BuildTestState;
  },

  serialize(value: BuildTestState | (string & {})): any {
    return value;
  },
};
