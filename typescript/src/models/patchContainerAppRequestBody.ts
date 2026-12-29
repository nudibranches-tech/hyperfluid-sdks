// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/** PATCH body for updating a container app's display metadata. */
export interface PatchContainerAppRequestBody {
  /**
   * Optional free-text description, at most 1000 characters. Pass `null` (or a
   * blank value) to clear an existing description.
   */
  description?: string | null | undefined;
  /** Human-readable display name. Must not be empty when provided; at most 255 characters. */
  name?: string | null | undefined;
  /**
   * Replacement tag list, under the platform tag rule: at most 20, none
   * blank, each at most 64 bytes, none reserved for the platform. A tag
   * already stored on the app is accepted as it is. Pass an empty array to
   * clear all tags.
   */
  tags?: string[] | null | undefined;
}

/** Converts `PatchContainerAppRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const PatchContainerAppRequestBodySerializer = {
  parse(json: any, path = "$"): PatchContainerAppRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["description", "name", "tags"]),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      name:
        json["name"] != null ? decodeString(json["name"], path, "name") : json["name"],
      tags:
        json["tags"] != null
          ? decodeList(json["tags"], path, "tags", (item: any, p: string, i: number) =>
              decodeString(item, p, i)
            )
          : json["tags"],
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
