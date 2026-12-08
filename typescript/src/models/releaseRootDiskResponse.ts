// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface ReleaseRootDiskResponse {
  /**
   * The volume that now holds the root disk. It becomes `Available` once
   * the operator has handed the disk over (seconds after the write).
   */
  volumeName: string;
}

/** Converts `ReleaseRootDiskResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ReleaseRootDiskResponseSerializer = {
  parse(json: any, path = "$"): ReleaseRootDiskResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["volume_name"]),
      volumeName: decodeString(json["volume_name"], path, "volume_name"),
    };
  },

  serialize(value: ReleaseRootDiskResponse): any {
    return {
      ...extraProperties(value, ["volumeName"]),
      volume_name: value.volumeName,
    };
  },
};
