// this file is @generated
import { decodeString } from "../decode.js";

export const RefStatus = {
  Pending: "pending",
  Done: "done",
  Failed: "failed",
  Skipped: "skipped",
} as const;
export type RefStatus = (typeof RefStatus)[keyof typeof RefStatus];

/** Converts `RefStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const RefStatusSerializer = {
  parse(json: any, path = "$"): RefStatus {
    return decodeString(json, path) as RefStatus;
  },

  serialize(value: RefStatus | (string & {})): any {
    return value;
  },
};
