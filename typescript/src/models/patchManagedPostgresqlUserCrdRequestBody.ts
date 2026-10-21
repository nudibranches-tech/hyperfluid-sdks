// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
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
  parse(json: any, path = "$"): PatchManagedPostgresqlUserCrdRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["description", "permission_level", "tags"]),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      permissionLevel:
        json["permission_level"] != null
          ? PermissionLevelSerializer.parse(
              json["permission_level"],
              decodePath(path, "permission_level")
            )
          : json["permission_level"],
      tags:
        json["tags"] != null
          ? decodeList(json["tags"], path, "tags", (item: any, p: string, i: number) =>
              decodeString(item, p, i)
            )
          : json["tags"],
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
