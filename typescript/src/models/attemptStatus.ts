// this file is @generated
import { decodeString } from "../decode.js";

export const AttemptStatus = {
  Covered: "covered",
  Candidate: "candidate",
  Blocked: "blocked",
} as const;
export type AttemptStatus = (typeof AttemptStatus)[keyof typeof AttemptStatus];

/** Converts `AttemptStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const AttemptStatusSerializer = {
  parse(json: any, path = "$"): AttemptStatus {
    return decodeString(json, path) as AttemptStatus;
  },

  serialize(value: AttemptStatus | (string & {})): any {
    return value;
  },
};
