// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface AttachVirtualMachineDiskRequestBody {
  /**
   * What the guest finds the disk by, `/dev/disk/by-id/virtio-<serial>`:
   * 1 to 20 characters of letters, digits, `_`, `.`, `+` and `-`, unique on
   * the virtual machine. It belongs to the attachment, not to the volume.
   */
  serial: string;
  /** Name of a volume of the virtual machine's environment. */
  volumeName: string;
}

/** Converts `AttachVirtualMachineDiskRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const AttachVirtualMachineDiskRequestBodySerializer = {
  parse(json: any, path = "$"): AttachVirtualMachineDiskRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["serial", "volume_name"]),
      serial: decodeString(json["serial"], path, "serial"),
      volumeName: decodeString(json["volume_name"], path, "volume_name"),
    };
  },

  serialize(value: AttachVirtualMachineDiskRequestBody): any {
    return {
      ...extraProperties(value, ["serial", "volumeName"]),
      serial: value.serial,
      volume_name: value.volumeName,
    };
  },
};
