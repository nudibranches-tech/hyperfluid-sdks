// this file is @generated
import { extraProperties } from "../json.js";
import { type PermissionLevel, PermissionLevelSerializer } from "./permissionLevel.js";

export interface CreateManagedPostgresqlUserCrdRequestBody {
  /** Optional description (DB-only). */
  description?: string | null | undefined;
  permissionLevel?: PermissionLevel | undefined;
  /** User-defined tags (DB-only). */
  tags?: string[] | undefined;
  /**
   * Postgres role name. Lowercase letters, digits and underscores; must start
   * with a letter or underscore. The CRD `metadata.name` is derived by
   * replacing `_` with `-`, so the same identifier shows up in the UI, the
   * Postgres cluster, and Kubernetes.
   */
  username: string;
}

/** Converts `CreateManagedPostgresqlUserCrdRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateManagedPostgresqlUserCrdRequestBodySerializer = {
  parse(json: any): CreateManagedPostgresqlUserCrdRequestBody {
    return {
      ...extraProperties(json, ["description", "permission_level", "tags", "username"]),
      description: json["description"],
      permissionLevel:
        json["permission_level"] != null
          ? PermissionLevelSerializer.parse(json["permission_level"])
          : undefined,
      tags: json["tags"],
      username: json["username"],
    };
  },

  serialize(value: CreateManagedPostgresqlUserCrdRequestBody): any {
    return {
      ...extraProperties(value, ["description", "permissionLevel", "tags", "username"]),
      description: value.description,
      permission_level:
        value.permissionLevel != null
          ? PermissionLevelSerializer.serialize(value.permissionLevel)
          : undefined,
      tags: value.tags,
      username: value.username,
    };
  },
};
