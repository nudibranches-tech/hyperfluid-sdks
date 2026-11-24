// this file is @generated
import { decodeString } from "../decode.js";
/** Whether the bucket is under Object Lock. */
export const BucketObjectLockStatus = {
  Enabled: "enabled",
  NotEnabled: "not_enabled",
  Unknown: "unknown",
} as const;
export type BucketObjectLockStatus =
  (typeof BucketObjectLockStatus)[keyof typeof BucketObjectLockStatus];

/** Converts `BucketObjectLockStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const BucketObjectLockStatusSerializer = {
  parse(json: any, path = "$"): BucketObjectLockStatus {
    return decodeString(json, path) as BucketObjectLockStatus;
  },

  serialize(value: BucketObjectLockStatus | (string & {})): any {
    return value;
  },
};
