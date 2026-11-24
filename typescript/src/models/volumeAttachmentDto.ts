// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type HfVolumeAttachmentState,
  HfVolumeAttachmentStateSerializer,
} from "./hfVolumeAttachmentState.js";
/** The virtual machine that holds a volume. */
export interface VolumeAttachmentDto {
  state: HfVolumeAttachmentState | (string & {});
  virtualMachineId?: string | null | undefined;
  virtualMachineName: string;
}

/** Converts `VolumeAttachmentDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const VolumeAttachmentDtoSerializer = {
  parse(json: any, path = "$"): VolumeAttachmentDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["state", "virtual_machine_id", "virtual_machine_name"]),
      state: HfVolumeAttachmentStateSerializer.parse(
        json["state"],
        decodePath(path, "state")
      ),
      virtualMachineId:
        json["virtual_machine_id"] != null
          ? decodeString(json["virtual_machine_id"], path, "virtual_machine_id")
          : json["virtual_machine_id"],
      virtualMachineName: decodeString(
        json["virtual_machine_name"],
        path,
        "virtual_machine_name"
      ),
    };
  },

  serialize(value: VolumeAttachmentDto): any {
    return {
      ...extraProperties(value, ["state", "virtualMachineId", "virtualMachineName"]),
      state: HfVolumeAttachmentStateSerializer.serialize(value.state),
      virtual_machine_id: value.virtualMachineId,
      virtual_machine_name: value.virtualMachineName,
    };
  },
};
