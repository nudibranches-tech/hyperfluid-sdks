// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type VolumeLifecycleAction,
  VolumeLifecycleActionSerializer,
} from "./volumeLifecycleAction.js";
/**
 * Audit payload for a volume lifecycle change made through the console. The
 * virtual machine fields are set for `attached` and `detached` only, the
 * sizes for `created` (`size_gib`) and `resized` (both).
 */
export interface VolumeLifecycleLog {
  action: VolumeLifecycleAction | (string & {});
  /**
   * The principal behind the change as `<kind>:<console id>`
   * (`user:<uuid>`, `service_account:<uuid>`), the way a service link names
   * its creator.
   */
  actor: string;
  harborId: string;
  organizationId: string;
  previousSizeGib?: number | null | undefined;
  sizeGib?: number | null | undefined;
  virtualMachineId?: string | null | undefined;
  virtualMachineName?: string | null | undefined;
  volumeId: string;
  volumeName: string;
}

/** Converts `VolumeLifecycleLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const VolumeLifecycleLogSerializer = {
  parse(json: any, path = "$"): VolumeLifecycleLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "action",
        "actor",
        "harbor_id",
        "organization_id",
        "previous_size_gib",
        "size_gib",
        "virtual_machine_id",
        "virtual_machine_name",
        "volume_id",
        "volume_name",
      ]),
      action: VolumeLifecycleActionSerializer.parse(
        json["action"],
        decodePath(path, "action")
      ),
      actor: decodeString(json["actor"], path, "actor"),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      previousSizeGib:
        json["previous_size_gib"] != null
          ? decodeInteger(json["previous_size_gib"], path, "previous_size_gib")
          : json["previous_size_gib"],
      sizeGib:
        json["size_gib"] != null
          ? decodeInteger(json["size_gib"], path, "size_gib")
          : json["size_gib"],
      virtualMachineId:
        json["virtual_machine_id"] != null
          ? decodeString(json["virtual_machine_id"], path, "virtual_machine_id")
          : json["virtual_machine_id"],
      virtualMachineName:
        json["virtual_machine_name"] != null
          ? decodeString(json["virtual_machine_name"], path, "virtual_machine_name")
          : json["virtual_machine_name"],
      volumeId: decodeString(json["volume_id"], path, "volume_id"),
      volumeName: decodeString(json["volume_name"], path, "volume_name"),
    };
  },

  serialize(value: VolumeLifecycleLog): any {
    return {
      ...extraProperties(value, [
        "action",
        "actor",
        "harborId",
        "organizationId",
        "previousSizeGib",
        "sizeGib",
        "virtualMachineId",
        "virtualMachineName",
        "volumeId",
        "volumeName",
      ]),
      action: VolumeLifecycleActionSerializer.serialize(value.action),
      actor: value.actor,
      harbor_id: value.harborId,
      organization_id: value.organizationId,
      previous_size_gib: value.previousSizeGib,
      size_gib: value.sizeGib,
      virtual_machine_id: value.virtualMachineId,
      virtual_machine_name: value.virtualMachineName,
      volume_id: value.volumeId,
      volume_name: value.volumeName,
    };
  },
};
