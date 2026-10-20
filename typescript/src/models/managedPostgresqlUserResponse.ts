// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeList, decodeObject, decodeString } from "../decode.js";

export interface ManagedPostgresqlUserResponse {
  conditions?: unknown | undefined;
  createdAt: Date;
  description?: string | null | undefined;
  id: string;
  managedPostgresqlId: string;
  observedPermissionLevel?: string | null | undefined;
  organizationId: string;
  permissionLevel: string;
  phase?: string | null | undefined;
  slug: string;
  tags: string[];
  updatedAt: Date;
  username: string;
}

/** Converts `ManagedPostgresqlUserResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ManagedPostgresqlUserResponseSerializer = {
  parse(json: any, path = "$"): ManagedPostgresqlUserResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "conditions",
        "created_at",
        "description",
        "id",
        "managed_postgresql_id",
        "observed_permission_level",
        "organization_id",
        "permission_level",
        "phase",
        "slug",
        "tags",
        "updated_at",
        "username",
      ]),
      conditions: json["conditions"],
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      id: decodeString(json["id"], path, "id"),
      managedPostgresqlId: decodeString(
        json["managed_postgresql_id"],
        path,
        "managed_postgresql_id"
      ),
      observedPermissionLevel:
        json["observed_permission_level"] != null
          ? decodeString(
              json["observed_permission_level"],
              path,
              "observed_permission_level"
            )
          : json["observed_permission_level"],
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      permissionLevel: decodeString(json["permission_level"], path, "permission_level"),
      phase:
        json["phase"] != null
          ? decodeString(json["phase"], path, "phase")
          : json["phase"],
      slug: decodeString(json["slug"], path, "slug"),
      tags: decodeList(json["tags"], path, "tags", (item: any, p: string, i: number) =>
        decodeString(item, p, i)
      ),
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
      username: decodeString(json["username"], path, "username"),
    };
  },

  serialize(value: ManagedPostgresqlUserResponse): any {
    return {
      ...extraProperties(value, [
        "conditions",
        "createdAt",
        "description",
        "id",
        "managedPostgresqlId",
        "observedPermissionLevel",
        "organizationId",
        "permissionLevel",
        "phase",
        "slug",
        "tags",
        "updatedAt",
        "username",
      ]),
      conditions: value.conditions,
      created_at: value.createdAt,
      description: value.description,
      id: value.id,
      managed_postgresql_id: value.managedPostgresqlId,
      observed_permission_level: value.observedPermissionLevel,
      organization_id: value.organizationId,
      permission_level: value.permissionLevel,
      phase: value.phase,
      slug: value.slug,
      tags: value.tags,
      updated_at: value.updatedAt,
      username: value.username,
    };
  },
};
