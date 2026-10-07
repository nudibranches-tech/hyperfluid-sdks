// this file is @generated
import { extraProperties } from "../json.js";

export interface UpdateGroupRequestBody {
  description?: string | null | undefined;
  name: string;
}

/** Converts `UpdateGroupRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateGroupRequestBodySerializer = {
  parse(json: any): UpdateGroupRequestBody {
    return {
      ...extraProperties(json, ["description", "name"]),
      description: json["description"],
      name: json["name"],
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
