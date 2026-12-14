// this file is @generated
import { decodeString } from "../decode.js";
/** The step a Build failed at: making the image ("Building app") or its tests ("Running tests"). */
export const BuildStep = {
  Image: "image",
  Tests: "tests",
} as const;
export type BuildStep = (typeof BuildStep)[keyof typeof BuildStep];

/** Converts `BuildStep` values from (`parse`) and to (`serialize`) their JSON form. */
export const BuildStepSerializer = {
  parse(json: any, path = "$"): BuildStep {
    return decodeString(json, path) as BuildStep;
  },

  serialize(value: BuildStep | (string & {})): any {
    return value;
  },
};
