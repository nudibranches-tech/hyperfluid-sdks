// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type VirtualMachineDiskState,
  VirtualMachineDiskStateSerializer,
} from "./virtualMachineDiskState.js";
/** One volume attached to a virtual machine. */
export interface VirtualMachineDiskDto {
  /** Where the disk shows in the guest, `/dev/disk/by-id/virtio-<serial>`. */
  guestPath: string;
  message?: string | null | undefined;
  /** Why the attachment is in this state, when it has a reason. */
  reason?: string | null | undefined;
  /** The serial the attachment carries: the guest sees the disk under it. */
  serial: string;
  state: VirtualMachineDiskState | (string & {});
  /** The volume's console id, once the operator has registered it. */
  volumeId?: string | null | undefined;
  /** Name of the volume, unique within the environment. */
  volumeName: string;
}

/** Converts `VirtualMachineDiskDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const VirtualMachineDiskDtoSerializer = {
  parse(json: any, path = "$"): VirtualMachineDiskDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "guest_path",
        "message",
        "reason",
        "serial",
        "state",
        "volume_id",
        "volume_name",
      ]),
      guestPath: decodeString(json["guest_path"], path, "guest_path"),
      message:
        json["message"] != null
          ? decodeString(json["message"], path, "message")
          : json["message"],
      reason:
        json["reason"] != null
          ? decodeString(json["reason"], path, "reason")
          : json["reason"],
      serial: decodeString(json["serial"], path, "serial"),
      state: VirtualMachineDiskStateSerializer.parse(
        json["state"],
        decodePath(path, "state")
      ),
      volumeId:
        json["volume_id"] != null
          ? decodeString(json["volume_id"], path, "volume_id")
          : json["volume_id"],
      volumeName: decodeString(json["volume_name"], path, "volume_name"),
    };
  },

  serialize(value: VirtualMachineDiskDto): any {
    return {
      ...extraProperties(value, [
        "guestPath",
        "message",
        "reason",
        "serial",
        "state",
        "volumeId",
        "volumeName",
      ]),
      guest_path: value.guestPath,
      message: value.message,
      reason: value.reason,
      serial: value.serial,
      state: VirtualMachineDiskStateSerializer.serialize(value.state),
      volume_id: value.volumeId,
      volume_name: value.volumeName,
    };
  },
};
