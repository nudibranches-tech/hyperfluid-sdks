// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type VirtualMachineChangeAction,
  VirtualMachineChangeActionSerializer,
} from "./virtualMachineChangeAction.js";
/** A change of a VM's configuration made through the console. */
export interface VirtualMachineChangeLog {
  action: VirtualMachineChangeAction | (string & {});
  /** `<kind>:<console id>`, as `VolumeLifecycleLog.actor`. */
  actor: string;
  after?: unknown | undefined;
  /**
   * The changed fields before the write (`{cpu, memory, disk}`, `{media, bootOrder, bootDisk}`,
   * `{clipboard, fileTransfer}` with `null` for a flag that was absent).
   */
  before?: unknown | undefined;
  harborId: string;
  organizationId: string;
  virtualMachineId: string;
  virtualMachineName: string;
  /** The adopting volume of `root_disk_released`. */
  volumeName?: string | null | undefined;
}

/** Converts `VirtualMachineChangeLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const VirtualMachineChangeLogSerializer = {
  parse(json: any, path = "$"): VirtualMachineChangeLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "action",
        "actor",
        "after",
        "before",
        "harbor_id",
        "organization_id",
        "virtual_machine_id",
        "virtual_machine_name",
        "volume_name",
      ]),
      action: VirtualMachineChangeActionSerializer.parse(
        json["action"],
        decodePath(path, "action")
      ),
      actor: decodeString(json["actor"], path, "actor"),
      after: json["after"],
      before: json["before"],
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      virtualMachineId: decodeString(
        json["virtual_machine_id"],
        path,
        "virtual_machine_id"
      ),
      virtualMachineName: decodeString(
        json["virtual_machine_name"],
        path,
        "virtual_machine_name"
      ),
      volumeName:
        json["volume_name"] != null
          ? decodeString(json["volume_name"], path, "volume_name")
          : json["volume_name"],
    };
  },

  serialize(value: VirtualMachineChangeLog): any {
    return {
      ...extraProperties(value, [
        "action",
        "actor",
        "after",
        "before",
        "harborId",
        "organizationId",
        "virtualMachineId",
        "virtualMachineName",
        "volumeName",
      ]),
      action: VirtualMachineChangeActionSerializer.serialize(value.action),
      actor: value.actor,
      after: value.after,
      before: value.before,
      harbor_id: value.harborId,
      organization_id: value.organizationId,
      virtual_machine_id: value.virtualMachineId,
      virtual_machine_name: value.virtualMachineName,
      volume_name: value.volumeName,
    };
  },
};
