// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ObjectStorageOwnerKeyRevealedLog,
  ObjectStorageOwnerKeyRevealedLogSerializer,
} from "./objectStorageOwnerKeyRevealedLog.js";
/**
 * A console-mediated read returned the raw value of a Ceph RGW
 * tenant-owner key (a Secret-Manager entry named under
 * `services/ceph/<binding>/owner/` or tagged `ceph-harbor-owner-user`, by
 * `harbor_binding_reconciler.rs`'s `publish_owner_credentials_to_console`).
 * The only observability left once that credential leaves Secret Manager —
 * see `handlers::secrets::read_secret_value`. Recorded through the acked
 * emitter: a reveal that cannot be recorded is refused.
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
