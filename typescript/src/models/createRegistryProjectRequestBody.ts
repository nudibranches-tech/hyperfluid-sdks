// this file is @generated
import { extraProperties } from "../json.js";

export interface CreateRegistryProjectRequestBody {
  description?: string | null | undefined;
  /** The `<project>` path segment in `<harbor>/<project>/<image>`. */
  name: string;
}

/** Converts `CreateRegistryProjectRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateRegistryProjectRequestBodySerializer = {
  parse(json: any): CreateRegistryProjectRequestBody {
    return {
      ...extraProperties(json, ["description", "name"]),
      description: json["description"],
      name: json["name"],
    };
  },

  serialize(value: CreateRegistryProjectRequestBody): any {
    return {
      ...extraProperties(value, ["description", "name"]),
      description: value.description,
      name: value.name,
    };
  },
};
