// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ManagedPostgresqlIdentityRolePasswordClearedLog,
  ManagedPostgresqlIdentityRolePasswordClearedLogSerializer,
} from "./managedPostgresqlIdentityRolePasswordClearedLog.js";
/**
 * The platform removed a password from one of its sign-in roles in a
 * managed PostgreSQL database.
 */
export interface AuditLogEventManagedPostgresqlIdentityRolePasswordClearedVariant {
  data: ManagedPostgresqlIdentityRolePasswordClearedLog;
  type: "managed_postgresql_identity_role_password_cleared";
}

/** Converts `AuditLogEventManagedPostgresqlIdentityRolePasswordClearedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventManagedPostgresqlIdentityRolePasswordClearedVariantSerializer =
  {
    parse(
      json: any,
      path = "$"
    ): AuditLogEventManagedPostgresqlIdentityRolePasswordClearedVariant {
      decodeObject(json, path);
      return {
        ...extraProperties(json, ["data", "type"]),
        data: ManagedPostgresqlIdentityRolePasswordClearedLogSerializer.parse(
          json["data"],
          decodePath(path, "data")
        ),
        type:
          json["type"] != null
            ? (decodeString(
                json["type"],
                path,
                "type"
              ) as "managed_postgresql_identity_role_password_cleared")
            : "managed_postgresql_identity_role_password_cleared",
      };
    },

    serialize(
      value: AuditLogEventManagedPostgresqlIdentityRolePasswordClearedVariant
    ): any {
      return {
        ...extraProperties(value, ["data", "type"]),
        data: ManagedPostgresqlIdentityRolePasswordClearedLogSerializer.serialize(
          value.data
        ),
        type: value.type ?? "managed_postgresql_identity_role_password_cleared",
      };
    },
  };
