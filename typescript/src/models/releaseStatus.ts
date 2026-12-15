// this file is @generated
import { decodeString } from "../decode.js";

export const ReleaseStatus = {
  Running: "running",
  Failed: "failed",
  Released: "released",
} as const;
export type ReleaseStatus = (typeof ReleaseStatus)[keyof typeof ReleaseStatus];

/** Converts `ReleaseStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const ReleaseStatusSerializer = {
  parse(json: any, path = "$"): ReleaseStatus {
    return decodeString(json, path) as ReleaseStatus;
  },

  serialize(value: ReleaseStatus | (string & {})): any {
    return value;
  },
};
