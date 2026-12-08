// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface ReleaseRootDiskRequestBody {
  /** Optional description of the volume, at most 500 characters. */
  description?: string | null | undefined;
  /**
   * Name of the volume the root disk becomes: a lowercase DNS-1123 label of
   * 1 to 57 characters, unique in the environment, not starting with `vm-`
   * or `hfvol-`.
   */
  volumeName: string;
}

/** Converts `ReleaseRootDiskRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const ReleaseRootDiskRequestBodySerializer = {
  parse(json: any, path = "$"): ReleaseRootDiskRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["description", "volume_name"]),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      volumeName: decodeString(json["volume_name"], path, "volume_name"),
    };
  },

  serialize(value: ReleaseRootDiskRequestBody): any {
    return {
      ...extraProperties(value, ["description", "volumeName"]),
      description: value.description,
      volume_name: value.volumeName,
    };
  },
};
