// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface ManagedPostgresqlIdentityLoginLog {
  /** The member's validated identity subject, the same value as the entry's `oauth_id`. */
  actor: string;
  harborId: string;
  /** `viewer` or `editor` when they enrolled; `null` when they left. */
  level?: string | null | undefined;
  managedPostgresqlId: string;
  organizationId: string;
  /** The database role, which the database's log names. */
  roleName: string;
}

/** Converts `ManagedPostgresqlIdentityLoginLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const ManagedPostgresqlIdentityLoginLogSerializer = {
  parse(json: any, path = "$"): ManagedPostgresqlIdentityLoginLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "actor",
        "harbor_id",
        "level",
        "managed_postgresql_id",
        "organization_id",
        "role_name",
      ]),
      actor: decodeString(json["actor"], path, "actor"),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      level:
        json["level"] != null
          ? decodeString(json["level"], path, "level")
          : json["level"],
      managedPostgresqlId: decodeString(
        json["managed_postgresql_id"],
        path,
        "managed_postgresql_id"
      ),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      roleName: decodeString(json["role_name"], path, "role_name"),
    };
  },

  serialize(value: ManagedPostgresqlIdentityLoginLog): any {
    return {
      ...extraProperties(value, [
        "actor",
        "harborId",
        "level",
        "managedPostgresqlId",
        "organizationId",
        "roleName",
      ]),
      actor: value.actor,
      harbor_id: value.harborId,
      level: value.level,
      managed_postgresql_id: value.managedPostgresqlId,
      organization_id: value.organizationId,
      role_name: value.roleName,
    };
  },
};
