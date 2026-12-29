// this file is @generated
import { decodeString } from "../decode.js";
/** How far a copy or a move of objects is. */
export const BucketTransferResult = {
  Requested: "requested",
  Completed: "completed",
  Failed: "failed",
} as const;
export type BucketTransferResult =
  (typeof BucketTransferResult)[keyof typeof BucketTransferResult];

/** Converts `BucketTransferResult` values from (`parse`) and to (`serialize`) their JSON form. */
export const BucketTransferResultSerializer = {
  parse(json: any, path = "$"): BucketTransferResult {
    return decodeString(json, path) as BucketTransferResult;
  },

  serialize(value: BucketTransferResult | (string & {})): any {
    return value;
  },
};
