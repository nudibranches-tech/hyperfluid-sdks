// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface VolumeFillDto {
  /**
   * The filesystem's capacity in bytes, a little over the volume's size
   * (the platform adds the file-system overhead).
   */
  capacityBytes?: number | null | undefined;
  /** The volume's name, as the Volumes list shows it. */
  name: string;
  /**
   * Bytes used on the volume's filesystem: the guest disk image's blocks,
   * so roughly what the guest has written (space it frees inside is only
   * returned if it discards).
   */
  usedBytes?: number | null | undefined;
}

/** Converts `VolumeFillDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const VolumeFillDtoSerializer = {
  parse(json: any, path = "$"): VolumeFillDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["capacity_bytes", "name", "used_bytes"]),
      capacityBytes:
        json["capacity_bytes"] != null
          ? decodeInteger(json["capacity_bytes"], path, "capacity_bytes")
          : json["capacity_bytes"],
      name: decodeString(json["name"], path, "name"),
      usedBytes:
        json["used_bytes"] != null
          ? decodeInteger(json["used_bytes"], path, "used_bytes")
          : json["used_bytes"],
    };
  },

  serialize(value: VolumeFillDto): any {
    return {
      ...extraProperties(value, ["capacityBytes", "name", "usedBytes"]),
      capacity_bytes: value.capacityBytes,
      name: value.name,
      used_bytes: value.usedBytes,
    };
  },
};
