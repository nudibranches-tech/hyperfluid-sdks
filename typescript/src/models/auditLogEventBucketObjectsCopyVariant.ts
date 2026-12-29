// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type BucketTransferLog,
  BucketTransferLogSerializer,
} from "./bucketTransferLog.js";
/**
 * A principal asked to copy selected objects of a bucket to another folder
 * or bucket, or that copy ended. Counts, never a list of
 * keys.
 */
export interface AuditLogEventBucketObjectsCopyVariant {
  data: BucketTransferLog;
  type: "bucket_objects_copy";
}

/** Converts `AuditLogEventBucketObjectsCopyVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventBucketObjectsCopyVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventBucketObjectsCopyVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: BucketTransferLogSerializer.parse(json["data"], decodePath(path, "data")),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "bucket_objects_copy")
          : "bucket_objects_copy",
    };
  },

  serialize(value: AuditLogEventBucketObjectsCopyVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: BucketTransferLogSerializer.serialize(value.data),
      type: value.type ?? "bucket_objects_copy",
    };
  },
};
