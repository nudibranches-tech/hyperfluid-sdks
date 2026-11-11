// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ObjectStorageReplicatedLog,
  ObjectStorageReplicatedLogSerializer,
} from "./objectStorageReplicatedLog.js";
/**
 * The Replication Manager read one bucket and copied it to the platform
 * backup target (ADR-0047 D6). Its identity reads every tenant's data, so
 * each run is recorded per bucket, reported by the operator once the run
 * ends; s0 records the reads themselves.
 */
export interface AuditLogEventObjectStorageReplicatedVariant {
  data: ObjectStorageReplicatedLog;
  type: "object_storage_replicated";
}

/** Converts `AuditLogEventObjectStorageReplicatedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventObjectStorageReplicatedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventObjectStorageReplicatedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: ObjectStorageReplicatedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "object_storage_replicated")
          : "object_storage_replicated",
    };
  },

  serialize(value: AuditLogEventObjectStorageReplicatedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: ObjectStorageReplicatedLogSerializer.serialize(value.data),
      type: value.type ?? "object_storage_replicated",
    };
  },
};
