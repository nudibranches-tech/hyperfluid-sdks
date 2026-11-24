// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type BucketCreatedLog, BucketCreatedLogSerializer } from "./bucketCreatedLog.js";
/**
 * A bucket was created through the console's REST door or s0's
 * delegated `CreateBucket`, with the options it was created with
 * (versioning, tag keys, lifecycle rule ids, Object Lock). Written once
 * the creation succeeded; never for one rolled back.
 */
export interface AuditLogEventBucketCreatedVariant {
  data: BucketCreatedLog;
  type: "bucket_created";
}

/** Converts `AuditLogEventBucketCreatedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventBucketCreatedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventBucketCreatedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: BucketCreatedLogSerializer.parse(json["data"], decodePath(path, "data")),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "bucket_created")
          : "bucket_created",
    };
  },

  serialize(value: AuditLogEventBucketCreatedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: BucketCreatedLogSerializer.serialize(value.data),
      type: value.type ?? "bucket_created",
    };
  },
};
