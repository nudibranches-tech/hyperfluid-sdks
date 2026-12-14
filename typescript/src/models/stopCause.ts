// this file is @generated
import { decodeString } from "../decode.js";
/** Who or what stopped a Preview. */
export const StopCause = {
  Person: "person",
  NoBuild: "no_build",
  Outside: "outside",
} as const;
export type StopCause = (typeof StopCause)[keyof typeof StopCause];

/** Converts `StopCause` values from (`parse`) and to (`serialize`) their JSON form. */
export const StopCauseSerializer = {
  parse(json: any, path = "$"): StopCause {
    return decodeString(json, path) as StopCause;
  },

  serialize(value: StopCause | (string & {})): any {
    return value;
  },
};
