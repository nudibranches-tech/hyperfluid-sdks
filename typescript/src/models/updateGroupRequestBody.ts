// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface UpdateGroupRequestBody {
  description?: string | null | undefined;
  name: string;
}

/** Converts `UpdateGroupRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateGroupRequestBodySerializer = {
  parse(json: any, path = "$"): UpdateGroupRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["description", "name"]),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      name: decodeString(json["name"], path, "name"),
    };
  },

  serialize(value: UpdateGroupRequestBody): any {
    return {
      ...extraProperties(value, ["description", "name"]),
      description: value.description,
      name: value.name,
    };
  },
};
