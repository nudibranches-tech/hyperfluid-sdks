// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface CreateRoleRequestBody {
  color?: string | null | undefined;
  description?: string | null | undefined;
  /** Role name, unique within the organization. System role names are reserved. */
  name: string;
  organizationId: string;
}

/** Converts `CreateRoleRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateRoleRequestBodySerializer = {
  parse(json: any, path = "$"): CreateRoleRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["color", "description", "name", "organization_id"]),
      color:
        json["color"] != null
          ? decodeString(json["color"], path, "color")
          : json["color"],
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      name: decodeString(json["name"], path, "name"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
    };
  },

  serialize(value: CreateRoleRequestBody): any {
    return {
      ...extraProperties(value, ["color", "description", "name", "organizationId"]),
      color: value.color,
      description: value.description,
      name: value.name,
      organization_id: value.organizationId,
    };
  },
};
