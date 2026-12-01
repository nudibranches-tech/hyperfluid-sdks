// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface AttachVirtualMachineDiskRequestBody {
  /**
   * Why the disk of a desktop that is not yours is changed (1 to 500
   * characters). Required when the virtual machine is a desktop and the
   * caller is not its owner, where the change is break-glass (ADR-0078,
   * C-BG-1) and is audited with it; ignored otherwise.
   */
  reason?: string | null | undefined;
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
      ...extraProperties(json, ["reason", "serial", "volume_name"]),
      reason:
        json["reason"] != null
          ? decodeString(json["reason"], path, "reason")
          : json["reason"],
      serial: decodeString(json["serial"], path, "serial"),
      volumeName: decodeString(json["volume_name"], path, "volume_name"),
    };
  },

  serialize(value: AttachVirtualMachineDiskRequestBody): any {
    return {
      ...extraProperties(value, ["reason", "serial", "volumeName"]),
      reason: value.reason,
      serial: value.serial,
      volume_name: value.volumeName,
    };
  },
};
