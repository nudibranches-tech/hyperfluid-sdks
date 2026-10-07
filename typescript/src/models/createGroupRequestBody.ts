// this file is @generated
import { extraProperties } from "../json.js";

export interface CreateGroupRequestBody {
  description?: string | null | undefined;
  /** Display name; unique within the organization. */
  name: string;
}

/** Converts `CreateGroupRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateGroupRequestBodySerializer = {
  parse(json: any): CreateGroupRequestBody {
    return {
      ...extraProperties(json, ["description", "name"]),
      description: json["description"],
      name: json["name"],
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
