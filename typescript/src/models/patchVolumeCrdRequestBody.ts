// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface PatchVolumeCrdRequestBody {
  /** The new description, at most 500 characters. An empty string clears it. */
  description?: string | null | undefined;
  /**
   * The new size in GiB. A volume can only grow, and only when its storage
   * class supports expansion.
   */
  sizeGib?: number | null | undefined;
}

/** Converts `PatchVolumeCrdRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const PatchVolumeCrdRequestBodySerializer = {
  parse(json: any, path = "$"): PatchVolumeCrdRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["description", "size_gib"]),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      sizeGib:
        json["size_gib"] != null
          ? decodeInteger(json["size_gib"], path, "size_gib")
          : json["size_gib"],
    };
  },

  serialize(value: PatchVolumeCrdRequestBody): any {
    return {
      ...extraProperties(value, ["description", "sizeGib"]),
      description: value.description,
      size_gib: value.sizeGib,
    };
  },
};
