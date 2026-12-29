// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ObjectStorageOwnerKeyRevealedLog,
  ObjectStorageOwnerKeyRevealedLogSerializer,
} from "./objectStorageOwnerKeyRevealedLog.js";
/**
 * The raw value of an object-storage owner key was read through the console. A reveal that
 * cannot be recorded is refused.
 */
export interface AuditLogEventObjectStorageOwnerKeyRevealedVariant {
  data: ObjectStorageOwnerKeyRevealedLog;
  type: "object_storage_owner_key_revealed";
}

/** Converts `AuditLogEventObjectStorageOwnerKeyRevealedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventObjectStorageOwnerKeyRevealedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventObjectStorageOwnerKeyRevealedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: ObjectStorageOwnerKeyRevealedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(
              json["type"],
              path,
              "type"
            ) as "object_storage_owner_key_revealed")
          : "object_storage_owner_key_revealed",
    };
  },

  serialize(value: AuditLogEventObjectStorageOwnerKeyRevealedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: ObjectStorageOwnerKeyRevealedLogSerializer.serialize(value.data),
      type: value.type ?? "object_storage_owner_key_revealed",
    };
  },
};
