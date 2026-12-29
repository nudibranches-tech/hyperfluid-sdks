// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ManagedPostgresqlTemporaryPasswordLog,
  ManagedPostgresqlTemporaryPasswordLogSerializer,
} from "./managedPostgresqlTemporaryPasswordLog.js";
/**
 * A member asked for a temporary password for a managed PostgreSQL
 * database.
 */
export interface AuditLogEventManagedPostgresqlTemporaryPasswordIssuedVariant {
  data: ManagedPostgresqlTemporaryPasswordLog;
  type: "managed_postgresql_temporary_password_issued";
}

/** Converts `AuditLogEventManagedPostgresqlTemporaryPasswordIssuedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventManagedPostgresqlTemporaryPasswordIssuedVariantSerializer = {
  parse(
    json: any,
    path = "$"
  ): AuditLogEventManagedPostgresqlTemporaryPasswordIssuedVariant {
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
            ) as "managed_postgresql_temporary_password_issued")
          : "managed_postgresql_temporary_password_issued",
    };
  },

  serialize(value: AuditLogEventManagedPostgresqlTemporaryPasswordIssuedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: ManagedPostgresqlTemporaryPasswordLogSerializer.serialize(value.data),
      type: value.type ?? "managed_postgresql_temporary_password_issued",
    };
  },
};
