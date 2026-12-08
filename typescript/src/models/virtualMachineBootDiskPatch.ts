// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** The boot disk a PATCH asks for. */
export interface VirtualMachineBootDiskPatch {
  /**
   * A volume of the virtual machine's environment, or `null` for the
   * built-in root disk.
   */
  volumeName?: string | null | undefined;
}

/** Converts `VirtualMachineBootDiskPatch` values from (`parse`) and to (`serialize`) their JSON form. */
export const VirtualMachineBootDiskPatchSerializer = {
  parse(json: any, path = "$"): VirtualMachineBootDiskPatch {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["volume_name"]),
      volumeName:
        json["volume_name"] != null
          ? decodeString(json["volume_name"], path, "volume_name")
          : json["volume_name"],
    };
  },

  serialize(value: VirtualMachineBootDiskPatch): any {
    return {
      ...extraProperties(value, ["volumeName"]),
      volume_name: value.volumeName,
    };
  },
};
