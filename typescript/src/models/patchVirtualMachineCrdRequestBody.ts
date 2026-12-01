// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type PlacementEditDto, PlacementEditDtoSerializer } from "./placementEditDto.js";
import {
  type VirtualMachinePortDto,
  VirtualMachinePortDtoSerializer,
} from "./virtualMachinePortDto.js";
import {
  type VolumeBackupInput,
  VolumeBackupInputSerializer,
} from "./volumeBackupInput.js";

export interface PatchVirtualMachineCrdRequestBody {
  /** Optional description (DB-only, not stored in CRD). */
  description?: string | null | undefined;
  /**
   * The ports the guest serves, replacing the declared ones. Only declared
   * ports are reachable from the rest of the environment. Absent leaves the
   * declaration untouched; an empty list closes every port. Takes effect
   * within seconds, without a restart.
   */
  networkPorts?: VirtualMachinePortDto[] | null | undefined;
  placement?: PlacementEditDto | null | undefined;
  /**
   * Turn port forwarding on (`true`) or off (`false`) for this VM
   * (ADR-0062). Absent leaves it untouched. `true` is refused with 403
   * `PORT_FORWARD_DISABLED` while the platform keeps port forwarding off.
   */
  portForward?: boolean | null | undefined;
  /**
   * Set to `true` to detach the installation media of a VM installed from
   * an installer image. Takes effect at the next restart.
   */
  removeInstallMedia?: boolean | null | undefined;
  /** Set to `true` to start the VM, `false` to stop it. */
  running?: boolean | null | undefined;
  /** User-defined tags (DB-only, not stored in CRD). */
  tags?: string[] | null | undefined;
  volumeBackup?: VolumeBackupInput | null | undefined;
}

/** Converts `PatchVirtualMachineCrdRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const PatchVirtualMachineCrdRequestBodySerializer = {
  parse(json: any, path = "$"): PatchVirtualMachineCrdRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "description",
        "network_ports",
        "placement",
        "port_forward",
        "remove_install_media",
        "running",
        "tags",
        "volume_backup",
      ]),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      networkPorts:
        json["network_ports"] != null
          ? decodeList(
              json["network_ports"],
              path,
              "network_ports",
              (item: any, p: string, i: number) =>
                VirtualMachinePortDtoSerializer.parse(item, decodePath(p, i))
            )
          : json["network_ports"],
      placement:
        json["placement"] != null
          ? PlacementEditDtoSerializer.parse(
              json["placement"],
              decodePath(path, "placement")
            )
          : json["placement"],
      portForward:
        json["port_forward"] != null
          ? decodeBoolean(json["port_forward"], path, "port_forward")
          : json["port_forward"],
      removeInstallMedia:
        json["remove_install_media"] != null
          ? decodeBoolean(json["remove_install_media"], path, "remove_install_media")
          : json["remove_install_media"],
      running:
        json["running"] != null
          ? decodeBoolean(json["running"], path, "running")
          : json["running"],
      tags:
        json["tags"] != null
          ? decodeList(json["tags"], path, "tags", (item: any, p: string, i: number) =>
              decodeString(item, p, i)
            )
          : json["tags"],
      volumeBackup:
        json["volume_backup"] != null
          ? VolumeBackupInputSerializer.parse(
              json["volume_backup"],
              decodePath(path, "volume_backup")
            )
          : json["volume_backup"],
    };
  },

  serialize(value: PatchVirtualMachineCrdRequestBody): any {
    return {
      ...extraProperties(value, [
        "description",
        "networkPorts",
        "placement",
        "portForward",
        "removeInstallMedia",
        "running",
        "tags",
        "volumeBackup",
      ]),
      description: value.description,
      network_ports:
        value.networkPorts != null
          ? value.networkPorts.map((item: any) =>
              VirtualMachinePortDtoSerializer.serialize(item)
            )
          : value.networkPorts,
      placement:
        value.placement != null
          ? PlacementEditDtoSerializer.serialize(value.placement)
          : value.placement,
      port_forward: value.portForward,
      remove_install_media: value.removeInstallMedia,
      running: value.running,
      tags: value.tags,
      volume_backup:
        value.volumeBackup != null
          ? VolumeBackupInputSerializer.serialize(value.volumeBackup)
          : value.volumeBackup,
    };
  },
};
