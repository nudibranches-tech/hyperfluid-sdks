// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodeString } from "../decode.js";
/**
 * A member asked for a temporary password for a managed PostgreSQL database,
 * or gave it up. Neither the password nor its verifier is here:
 * the console never has the first.
 */
export interface ManagedPostgresqlTemporaryPasswordLog {
  /** Id of the member who acted, the same value as the entry's `oauth_id`. */
  actor: string;
  /** When the password ends by itself; `null` when it was given up. */
  expiresAt?: Date | null | undefined;
  harborId: string;
  managedPostgresqlId: string;
  organizationId: string;
  roleName: string;
}

/** Converts `ManagedPostgresqlTemporaryPasswordLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const ManagedPostgresqlTemporaryPasswordLogSerializer = {
  parse(json: any, path = "$"): ManagedPostgresqlTemporaryPasswordLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "actor",
        "expires_at",
        "harbor_id",
        "managed_postgresql_id",
        "organization_id",
        "role_name",
      ]),
      actor: decodeString(json["actor"], path, "actor"),
      expiresAt:
        json["expires_at"] != null
          ? decodeDateTime(json["expires_at"], path, "expires_at")
          : json["expires_at"],
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      managedPostgresqlId: decodeString(
        json["managed_postgresql_id"],
        path,
        "managed_postgresql_id"
      ),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      roleName: decodeString(json["role_name"], path, "role_name"),
    };
  },

  serialize(value: ManagedPostgresqlTemporaryPasswordLog): any {
    return {
      ...extraProperties(value, [
        "actor",
        "expiresAt",
        "harborId",
        "managedPostgresqlId",
        "organizationId",
        "roleName",
      ]),
      actor: value.actor,
      expires_at: value.expiresAt,
      harbor_id: value.harborId,
      managed_postgresql_id: value.managedPostgresqlId,
      organization_id: value.organizationId,
      role_name: value.roleName,
    };
  },
};
