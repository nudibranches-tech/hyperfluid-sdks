// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface UpdateRoleRequestBody {
  color?: string | null | undefined;
  description?: string | null | undefined;
  name: string;
}

/** Converts `UpdateRoleRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateRoleRequestBodySerializer = {
  parse(json: any, path = "$"): UpdateRoleRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["color", "description", "name"]),
      color:
        json["color"] != null
          ? decodeString(json["color"], path, "color")
          : json["color"],
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      name: decodeString(json["name"], path, "name"),
    };
  },

  serialize(value: UpdateRoleRequestBody): any {
    return {
      ...extraProperties(value, ["color", "description", "name"]),
      color: value.color,
      description: value.description,
      name: value.name,
    };
  },
};
