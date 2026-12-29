// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type BucketTransferLog,
  BucketTransferLogSerializer,
} from "./bucketTransferLog.js";
/** As `BucketObjectsCopy`, the originals being deleted. */
export interface AuditLogEventBucketObjectsMoveVariant {
  data: BucketTransferLog;
  type: "bucket_objects_move";
}

/** Converts `AuditLogEventBucketObjectsMoveVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventBucketObjectsMoveVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventBucketObjectsMoveVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: BucketTransferLogSerializer.parse(json["data"], decodePath(path, "data")),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "bucket_objects_move")
          : "bucket_objects_move",
    };
  },

  serialize(value: AuditLogEventBucketObjectsMoveVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: BucketTransferLogSerializer.serialize(value.data),
      type: value.type ?? "bucket_objects_move",
    };
  },
};
