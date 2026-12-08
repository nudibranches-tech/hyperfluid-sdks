// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** An ISO attached to a virtual machine as a CD-ROM (ADR-0079 D6). */
export interface VirtualMachineMediaDto {
  /** Object key of the ISO in that source. */
  imageKey: string;
  /** The image source the ISO is read from; absent means `default`. */
  imageSourceRef?: string | null | undefined;
  /**
   * Name of the entry, unique on the virtual machine; the boot-order entry
   * is `media:<name>`.
   */
  name: string;
}

/** Converts `VirtualMachineMediaDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const VirtualMachineMediaDtoSerializer = {
  parse(json: any, path = "$"): VirtualMachineMediaDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["image_key", "image_source_ref", "name"]),
      imageKey: decodeString(json["image_key"], path, "image_key"),
      imageSourceRef:
        json["image_source_ref"] != null
          ? decodeString(json["image_source_ref"], path, "image_source_ref")
          : json["image_source_ref"],
      name: decodeString(json["name"], path, "name"),
    };
  },

  serialize(value: VirtualMachineMediaDto): any {
    return {
      ...extraProperties(value, ["imageKey", "imageSourceRef", "name"]),
      image_key: value.imageKey,
      image_source_ref: value.imageSourceRef,
      name: value.name,
    };
  },
};
