// this file is @generated
import { decodeString } from "../decode.js";
/**
 * What a bucket's versioning may be set to. It cannot go back to
 * `unversioned`: an S3 bucket's versioning is suspended, never removed.
 */
export const BucketVersioningSetting = {
  Enabled: "enabled",
  Suspended: "suspended",
} as const;
export type BucketVersioningSetting =
  (typeof BucketVersioningSetting)[keyof typeof BucketVersioningSetting];

/** Converts `BucketVersioningSetting` values from (`parse`) and to (`serialize`) their JSON form. */
export const BucketVersioningSettingSerializer = {
  parse(json: any, path = "$"): BucketVersioningSetting {
    return decodeString(json, path) as BucketVersioningSetting;
  },

  serialize(value: BucketVersioningSetting | (string & {})): any {
    return value;
  },
};
