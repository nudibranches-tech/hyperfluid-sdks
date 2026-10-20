// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ObjectStorageUsageCollectedLog,
  ObjectStorageUsageCollectedLogSerializer,
} from "./objectStorageUsageCollectedLog.js";
/**
 * The platform's usage sweep read the organization's buckets on one
 * backend (ADR-0048 D5: the collector's principal is named, and it is
 * audited like every other job that reads object data). One event per
 * sweep per (organization, backend), reported by the operator through
 * the internal API.
 */
export interface AuditLogEventObjectStorageUsageCollectedVariant {
  data: ObjectStorageUsageCollectedLog;
  type: "object_storage_usage_collected";
}

/** Converts `AuditLogEventObjectStorageUsageCollectedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventObjectStorageUsageCollectedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventObjectStorageUsageCollectedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: ObjectStorageUsageCollectedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "object_storage_usage_collected")
          : "object_storage_usage_collected",
    };
  },

  serialize(value: AuditLogEventObjectStorageUsageCollectedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: ObjectStorageUsageCollectedLogSerializer.serialize(value.data),
      type: value.type ?? "object_storage_usage_collected",
    };
  },
};
