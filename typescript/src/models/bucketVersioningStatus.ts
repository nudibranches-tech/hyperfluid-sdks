// this file is @generated
import { decodeString } from "../decode.js";
/** What the backend holds for the bucket. */
export const BucketVersioningStatus = {
  Unversioned: "unversioned",
  Enabled: "enabled",
  Suspended: "suspended",
  Unknown: "unknown",
} as const;
export type BucketVersioningStatus =
  (typeof BucketVersioningStatus)[keyof typeof BucketVersioningStatus];

/** Converts `BucketVersioningStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const BucketVersioningStatusSerializer = {
  parse(json: any, path = "$"): BucketVersioningStatus {
    return decodeString(json, path) as BucketVersioningStatus;
  },

  serialize(value: BucketVersioningStatus | (string & {})): any {
    return value;
  },
};
