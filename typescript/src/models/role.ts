// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeDateTime, decodeObject, decodeString } from "../decode.js";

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
  parse(json: any, path = "$"): Role {
    decodeObject(json, path);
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
      color:
        json["color"] != null
          ? decodeString(json["color"], path, "color")
          : json["color"],
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      id: decodeString(json["id"], path, "id"),
      isSystem: decodeBoolean(json["is_system"], path, "is_system"),
      name: decodeString(json["name"], path, "name"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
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
