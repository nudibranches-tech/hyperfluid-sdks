// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface CreateRegistryProjectRequestBody {
  description?: string | null | undefined;
  /** The `<project>` path segment in `<harbor>/<project>/<image>`. */
  name: string;
}

/** Converts `CreateRegistryProjectRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateRegistryProjectRequestBodySerializer = {
  parse(json: any, path = "$"): CreateRegistryProjectRequestBody {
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

  serialize(value: CreateRegistryProjectRequestBody): any {
    return {
      ...extraProperties(value, ["description", "name"]),
      description: value.description,
      name: value.name,
    };
  },
};
