// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface CreateVolumeCrdRequestBody {
  /** Optional description, at most 500 characters. */
  description?: string | null | undefined;
  /**
   * Volume name, the `HfVolume`'s `metadata.name`: a lowercase DNS-1123
   * label of 1 to 57 characters, so that `hfvol-<name>` still fits a
   * Kubernetes name. Unique in the environment.
   */
  name: string;
  /** Size in GiB, 1 to 65536. A volume can only grow afterwards. */
  sizeGib: number;
  /**
   * The volume backend to place the volume on. Absent lets the platform
   * choose (the environment, organization or platform default).
   */
  volumeBackend?: string | null | undefined;
}

/** Converts `CreateVolumeCrdRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateVolumeCrdRequestBodySerializer = {
  parse(json: any, path = "$"): CreateVolumeCrdRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["description", "name", "size_gib", "volume_backend"]),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      name: decodeString(json["name"], path, "name"),
      sizeGib: decodeInteger(json["size_gib"], path, "size_gib"),
      volumeBackend:
        json["volume_backend"] != null
          ? decodeString(json["volume_backend"], path, "volume_backend")
          : json["volume_backend"],
    };
  },

  serialize(value: CreateVolumeCrdRequestBody): any {
    return {
      ...extraProperties(value, ["description", "name", "sizeGib", "volumeBackend"]),
      description: value.description,
      name: value.name,
      size_gib: value.sizeGib,
      volume_backend: value.volumeBackend,
    };
  },
};
