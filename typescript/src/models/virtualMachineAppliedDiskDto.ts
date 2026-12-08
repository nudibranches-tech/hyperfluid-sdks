// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** A data disk the guest booted with. */
export interface VirtualMachineAppliedDiskDto {
  serial: string;
  volumeName: string;
}

/** Converts `VirtualMachineAppliedDiskDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const VirtualMachineAppliedDiskDtoSerializer = {
  parse(json: any, path = "$"): VirtualMachineAppliedDiskDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["serial", "volume_name"]),
      serial: decodeString(json["serial"], path, "serial"),
      volumeName: decodeString(json["volume_name"], path, "volume_name"),
    };
  },

  serialize(value: VirtualMachineAppliedDiskDto): any {
    return {
      ...extraProperties(value, ["serial", "volumeName"]),
      serial: value.serial,
      volume_name: value.volumeName,
    };
  },
};
