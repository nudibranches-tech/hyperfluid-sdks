// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/**
 * PATCH body for updating an app instance's display metadata. Use `PATCH .../crd` to change its
 * parameters.
 */
export interface PatchAppInstanceRequestBody {
  /** Optional free-text description. Pass `null` to clear an existing description. */
  description?: string | null | undefined;
  /**
   * Replacement tag list, under the platform tag rule: at most 20, none
   * blank, each at most 64 bytes, none reserved for the platform. A tag
   * already stored on the instance is accepted as it is. Pass an empty
   * array to clear all tags.
   */
  tags?: string[] | null | undefined;
}

/** Converts `PatchAppInstanceRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const PatchAppInstanceRequestBodySerializer = {
  parse(json: any, path = "$"): PatchAppInstanceRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["description", "tags"]),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      tags:
        json["tags"] != null
          ? decodeList(json["tags"], path, "tags", (item: any, p: string, i: number) =>
              decodeString(item, p, i)
            )
          : json["tags"],
    };
  },

  serialize(value: PatchAppInstanceRequestBody): any {
    return {
      ...extraProperties(value, ["description", "tags"]),
      description: value.description,
      tags: value.tags,
    };
  },
};
