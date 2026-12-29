// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ManagedPostgresqlTemporaryPasswordLog,
  ManagedPostgresqlTemporaryPasswordLogSerializer,
} from "./managedPostgresqlTemporaryPasswordLog.js";
/** A member gave their temporary password up before its end. */
export interface AuditLogEventManagedPostgresqlTemporaryPasswordRevokedVariant {
  data: ManagedPostgresqlTemporaryPasswordLog;
  type: "managed_postgresql_temporary_password_revoked";
}

/** Converts `AuditLogEventManagedPostgresqlTemporaryPasswordRevokedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventManagedPostgresqlTemporaryPasswordRevokedVariantSerializer = {
  parse(
    json: any,
    path = "$"
  ): AuditLogEventManagedPostgresqlTemporaryPasswordRevokedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: ManagedPostgresqlTemporaryPasswordLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(
              json["type"],
              path,
              "type"
            ) as "managed_postgresql_temporary_password_revoked")
          : "managed_postgresql_temporary_password_revoked",
    };
  },

  serialize(value: AuditLogEventManagedPostgresqlTemporaryPasswordRevokedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: ManagedPostgresqlTemporaryPasswordLogSerializer.serialize(value.data),
      type: value.type ?? "managed_postgresql_temporary_password_revoked",
    };
  },
};
