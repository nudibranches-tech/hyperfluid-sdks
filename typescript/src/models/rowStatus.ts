// this file is @generated
import { decodeString } from "../decode.js";

export const RowStatus = {
  Proposed: "proposed",
  Kept: "kept",
  Dropped: "dropped",
} as const;
export type RowStatus = (typeof RowStatus)[keyof typeof RowStatus];

/** Converts `RowStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const RowStatusSerializer = {
  parse(json: any, path = "$"): RowStatus {
    return decodeString(json, path) as RowStatus;
  },

  serialize(value: RowStatus | (string & {})): any {
    return value;
  },
};
