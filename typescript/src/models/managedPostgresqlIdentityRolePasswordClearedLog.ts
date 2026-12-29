// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * The platform removed a password from one of its own roles in a managed
 * PostgreSQL database: one it had not set there, on a
 * member's role or on the shared one of their level. PostgreSQL does not say
 * who set it, so the entry names the role only.
 */
export interface ManagedPostgresqlIdentityRolePasswordClearedLog {
  harborId: string;
  managedPostgresqlId: string;
  organizationId: string;
  roleName: string;
}

/** Converts `ManagedPostgresqlIdentityRolePasswordClearedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const ManagedPostgresqlIdentityRolePasswordClearedLogSerializer = {
  parse(json: any, path = "$"): ManagedPostgresqlIdentityRolePasswordClearedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "harbor_id",
        "managed_postgresql_id",
        "organization_id",
        "role_name",
      ]),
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

  serialize(value: ManagedPostgresqlIdentityRolePasswordClearedLog): any {
    return {
      ...extraProperties(value, [
        "harborId",
        "managedPostgresqlId",
        "organizationId",
        "roleName",
      ]),
      harbor_id: value.harborId,
      managed_postgresql_id: value.managedPostgresqlId,
      organization_id: value.organizationId,
      role_name: value.roleName,
    };
  },
};
