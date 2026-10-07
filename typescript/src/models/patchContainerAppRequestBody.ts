// this file is @generated
import { extraProperties } from "../json.js";
/**
 * PATCH body for updating a container app's display metadata.
 *
 * All fields are optional; omitting a field leaves the stored value unchanged.
 * To explicitly clear `description`, pass `"description": null`.
 */
export interface PatchContainerAppRequestBody {
  /** Optional free-text description. Pass `null` to clear an existing description. */
  description?: string | null | undefined;
  /** Human-readable display name. Must not be empty when provided. */
  name?: string | null | undefined;
  /** Replacement tag list. Pass an empty array to clear all tags. */
  tags?: string[] | null | undefined;
}

/** Converts `PatchContainerAppRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const PatchContainerAppRequestBodySerializer = {
  parse(json: any): PatchContainerAppRequestBody {
    return {
      ...extraProperties(json, ["description", "name", "tags"]),
      description: json["description"],
      name: json["name"],
      tags: json["tags"],
    };
  },

  serialize(value: PatchContainerAppRequestBody): any {
    return {
      ...extraProperties(value, ["description", "name", "tags"]),
      description: value.description,
      name: value.name,
      tags: value.tags,
    };
  },
};
