// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";

export interface Role {
  color?: string | null | undefined;
  createdAt: Date;
  description?: string | null | undefined;
  id: string;
  isSystem: boolean;
  name: string;
  organizationId: string;
  updatedAt: Date;
}

/** Converts `Role` values from (`parse`) and to (`serialize`) their JSON form. */
export const RoleSerializer = {
  parse(json: any): Role {
    return {
      ...extraProperties(json, [
        "color",
        "created_at",
        "description",
        "id",
        "is_system",
        "name",
        "organization_id",
        "updated_at",
      ]),
      color: json["color"],
      createdAt: parseDateTime(json["created_at"]),
      description: json["description"],
      id: json["id"],
      isSystem: json["is_system"],
      name: json["name"],
      organizationId: json["organization_id"],
      updatedAt: parseDateTime(json["updated_at"]),
    };
  },

  serialize(value: Role): any {
    return {
      ...extraProperties(value, [
        "color",
        "createdAt",
        "description",
        "id",
        "isSystem",
        "name",
        "organizationId",
        "updatedAt",
      ]),
      color: value.color,
      created_at: value.createdAt,
      description: value.description,
      id: value.id,
      is_system: value.isSystem,
      name: value.name,
      organization_id: value.organizationId,
      updated_at: value.updatedAt,
    };
  },
};
