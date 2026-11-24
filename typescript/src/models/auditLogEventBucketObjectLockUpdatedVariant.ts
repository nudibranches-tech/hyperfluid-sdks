// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type BucketObjectLockUpdatedLog,
  BucketObjectLockUpdatedLogSerializer,
} from "./bucketObjectLockUpdatedLog.js";
/**
 * A locked bucket's default retention was set, changed or cleared,
 * through the console or s0's delegated `PutObjectLockConfiguration`.
 */
export interface AuditLogEventBucketObjectLockUpdatedVariant {
  data: BucketObjectLockUpdatedLog;
  type: "bucket_object_lock_updated";
}

/** Converts `AuditLogEventBucketObjectLockUpdatedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventBucketObjectLockUpdatedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventBucketObjectLockUpdatedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: BucketObjectLockUpdatedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "bucket_object_lock_updated")
          : "bucket_object_lock_updated",
    };
  },

  serialize(value: AuditLogEventBucketObjectLockUpdatedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: BucketObjectLockUpdatedLogSerializer.serialize(value.data),
      type: value.type ?? "bucket_object_lock_updated",
    };
  },
};
