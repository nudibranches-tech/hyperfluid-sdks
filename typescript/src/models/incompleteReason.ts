// this file is @generated
import { decodeString } from "../decode.js";

export const IncompleteReason = {
  Outdated: "outdated",
  LastScanFailed: "last_scan_failed",
  Truncated: "truncated",
} as const;
export type IncompleteReason = (typeof IncompleteReason)[keyof typeof IncompleteReason];

/** Converts `IncompleteReason` values from (`parse`) and to (`serialize`) their JSON form. */
export const IncompleteReasonSerializer = {
  parse(json: any, path = "$"): IncompleteReason {
    return decodeString(json, path) as IncompleteReason;
  },

  serialize(value: IncompleteReason | (string & {})): any {
    return value;
  },
};
