// this file is @generated
import { extraProperties } from "../json.js";

export interface UpdateSecretRequestBody {
  /** `null` clears the description; absent keeps the current value. */
  description?: string | null | undefined;
  tags?: string[] | null | undefined;
  value?: unknown | undefined;
}

/** Converts `UpdateSecretRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateSecretRequestBodySerializer = {
  parse(json: any): UpdateSecretRequestBody {
    return {
      ...extraProperties(json, ["description", "tags", "value"]),
      description: json["description"],
      tags: json["tags"],
      value: json["value"],
    };
  },

  serialize(value: UpdateSecretRequestBody): any {
    return {
      ...extraProperties(value, ["description", "tags", "value"]),
      description: value.description,
      tags: value.tags,
      value: value.value,
    };
  },
};
