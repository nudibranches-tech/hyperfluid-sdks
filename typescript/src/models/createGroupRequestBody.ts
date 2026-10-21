// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface CreateGroupRequestBody {
  description?: string | null | undefined;
  /** Display name; unique within the organization. */
  name: string;
}

/** Converts `CreateGroupRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateGroupRequestBodySerializer = {
  parse(json: any, path = "$"): CreateGroupRequestBody {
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

  serialize(value: CreateGroupRequestBody): any {
    return {
      ...extraProperties(value, ["description", "name"]),
      description: value.description,
      name: value.name,
    };
  },
};
