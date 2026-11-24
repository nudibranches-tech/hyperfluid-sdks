// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type BucketLifecycleUpdatedLog,
  BucketLifecycleUpdatedLogSerializer,
} from "./bucketLifecycleUpdatedLog.js";
/**
 * A bucket's lifecycle rules were replaced or removed, through the
 * console or s0's delegated lifecycle operations: rules can delete data,
 * so every change is on the record.
 */
export interface AuditLogEventBucketLifecycleUpdatedVariant {
  data: BucketLifecycleUpdatedLog;
  type: "bucket_lifecycle_updated";
}

/** Converts `AuditLogEventBucketLifecycleUpdatedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventBucketLifecycleUpdatedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventBucketLifecycleUpdatedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: BucketLifecycleUpdatedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "bucket_lifecycle_updated")
          : "bucket_lifecycle_updated",
    };
  },

  serialize(value: AuditLogEventBucketLifecycleUpdatedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: BucketLifecycleUpdatedLogSerializer.serialize(value.data),
      type: value.type ?? "bucket_lifecycle_updated",
    };
  },
};
