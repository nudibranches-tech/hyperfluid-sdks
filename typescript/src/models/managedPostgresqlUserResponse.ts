// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";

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
  parse(json: any): ManagedPostgresqlUserResponse {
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
      createdAt: parseDateTime(json["created_at"]),
      description: json["description"],
      id: json["id"],
      managedPostgresqlId: json["managed_postgresql_id"],
      observedPermissionLevel: json["observed_permission_level"],
      organizationId: json["organization_id"],
      permissionLevel: json["permission_level"],
      phase: json["phase"],
      slug: json["slug"],
      tags: json["tags"],
      updatedAt: parseDateTime(json["updated_at"]),
      username: json["username"],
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
