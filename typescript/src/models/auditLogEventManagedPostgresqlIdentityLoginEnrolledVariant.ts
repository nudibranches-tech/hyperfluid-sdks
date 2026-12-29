// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ManagedPostgresqlIdentityLoginLog,
  ManagedPostgresqlIdentityLoginLogSerializer,
} from "./managedPostgresqlIdentityLoginLog.js";
/**
 * A member asked for a role in a managed PostgreSQL database, to sign in
 * to it with the organization account.
 */
export interface AuditLogEventManagedPostgresqlIdentityLoginEnrolledVariant {
  data: ManagedPostgresqlIdentityLoginLog;
  type: "managed_postgresql_identity_login_enrolled";
}

/** Converts `AuditLogEventManagedPostgresqlIdentityLoginEnrolledVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventManagedPostgresqlIdentityLoginEnrolledVariantSerializer = {
  parse(
    json: any,
    path = "$"
  ): AuditLogEventManagedPostgresqlIdentityLoginEnrolledVariant {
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
            ) as "managed_postgresql_identity_login_enrolled")
          : "managed_postgresql_identity_login_enrolled",
    };
  },

  serialize(value: AuditLogEventManagedPostgresqlIdentityLoginEnrolledVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: ManagedPostgresqlIdentityLoginLogSerializer.serialize(value.data),
      type: value.type ?? "managed_postgresql_identity_login_enrolled",
    };
  },
};
