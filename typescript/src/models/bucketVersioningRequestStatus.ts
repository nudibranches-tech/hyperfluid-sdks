// this file is @generated
import { decodeString } from "../decode.js";
/**
 * What a versioning write asks for. `unset` is the escape door of a
 * versioning the backend never held (a create-time setting the zone
 * refused): it removes the setting, and is refused once the backend holds
 * versioning or the bucket is under Object Lock.
 */
export const BucketVersioningRequestStatus = {
  Enabled: "enabled",
  Suspended: "suspended",
  Unset: "unset",
} as const;
export type BucketVersioningRequestStatus =
  (typeof BucketVersioningRequestStatus)[keyof typeof BucketVersioningRequestStatus];

/** Converts `BucketVersioningRequestStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const BucketVersioningRequestStatusSerializer = {
  parse(json: any, path = "$"): BucketVersioningRequestStatus {
    return decodeString(json, path) as BucketVersioningRequestStatus;
  },

  serialize(value: BucketVersioningRequestStatus | (string & {})): any {
    return value;
  },
};
