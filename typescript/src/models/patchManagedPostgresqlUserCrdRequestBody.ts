// this file is @generated
import { extraProperties } from "../json.js";
import { type PermissionLevel, PermissionLevelSerializer } from "./permissionLevel.js";

export interface PatchManagedPostgresqlUserCrdRequestBody {
  /** Optional description (DB-only). */
  description?: string | null | undefined;
  permissionLevel?: PermissionLevel | null | undefined;
  /** User-defined tags (DB-only). */
  tags?: string[] | null | undefined;
}

/** Converts `PatchManagedPostgresqlUserCrdRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const PatchManagedPostgresqlUserCrdRequestBodySerializer = {
  parse(json: any): PatchManagedPostgresqlUserCrdRequestBody {
    return {
      ...extraProperties(json, ["description", "permission_level", "tags"]),
      description: json["description"],
      permissionLevel:
        json["permission_level"] != null
          ? PermissionLevelSerializer.parse(json["permission_level"])
          : json["permission_level"],
      tags: json["tags"],
    };
  },

  serialize(value: PatchManagedPostgresqlUserCrdRequestBody): any {
    return {
      ...extraProperties(value, ["description", "permissionLevel", "tags"]),
      description: value.description,
      permission_level:
        value.permissionLevel != null
          ? PermissionLevelSerializer.serialize(value.permissionLevel)
          : value.permissionLevel,
      tags: value.tags,
    };
  },
};
