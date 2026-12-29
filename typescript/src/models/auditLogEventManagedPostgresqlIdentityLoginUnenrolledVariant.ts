// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ManagedPostgresqlIdentityLoginLog,
  ManagedPostgresqlIdentityLoginLogSerializer,
} from "./managedPostgresqlIdentityLoginLog.js";
/** A member gave that role up. */
export interface AuditLogEventManagedPostgresqlIdentityLoginUnenrolledVariant {
  data: ManagedPostgresqlIdentityLoginLog;
  type: "managed_postgresql_identity_login_unenrolled";
}

/** Converts `AuditLogEventManagedPostgresqlIdentityLoginUnenrolledVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventManagedPostgresqlIdentityLoginUnenrolledVariantSerializer = {
  parse(
    json: any,
    path = "$"
  ): AuditLogEventManagedPostgresqlIdentityLoginUnenrolledVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: ManagedPostgresqlIdentityLoginLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(
              json["type"],
              path,
              "type"
            ) as "managed_postgresql_identity_login_unenrolled")
          : "managed_postgresql_identity_login_unenrolled",
    };
  },

  serialize(value: AuditLogEventManagedPostgresqlIdentityLoginUnenrolledVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: ManagedPostgresqlIdentityLoginLogSerializer.serialize(value.data),
      type: value.type ?? "managed_postgresql_identity_login_unenrolled",
    };
  },
};
