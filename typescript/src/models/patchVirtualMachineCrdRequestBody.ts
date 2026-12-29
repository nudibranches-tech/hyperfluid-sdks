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
  type VirtualMachineBootDiskPatch,
  VirtualMachineBootDiskPatchSerializer,
} from "./virtualMachineBootDiskPatch.js";
import {
  type VirtualMachineMediaDto,
  VirtualMachineMediaDtoSerializer,
} from "./virtualMachineMediaDto.js";
import {
  type VirtualMachinePortDto,
  VirtualMachinePortDtoSerializer,
} from "./virtualMachinePortDto.js";
import {
  type VirtualMachineResourcesPatch,
  VirtualMachineResourcesPatchSerializer,
} from "./virtualMachineResourcesPatch.js";
import {
  type VolumeBackupInput,
  VolumeBackupInputSerializer,
} from "./volumeBackupInput.js";
import { type WorkloadEgress, WorkloadEgressSerializer } from "./workloadEgress.js";

export interface PatchVirtualMachineCrdRequestBody {
  bootDisk?: VirtualMachineBootDiskPatch | null | undefined;
  /**
   * The boot order, replacing the spec's: `rootDisk`,
   * `bootDisk`, `installer` or `media:<name>`, at most 5, distinct. It
   * sets the boot precedence: boot-layout devices it leaves out still boot
   * after it, in the built-in order. Staged. `[]` returns to the built-in
   * order; absent leaves it untouched.
   */
  bootOrder?: string[] | null | undefined;
  /** Optional description. */
  description?: string | null | undefined;
  egress?: WorkloadEgress | null | undefined;
  /**
   * The ISO images attached as CD-ROMs (at most 2), replacing the spec's. Staged: applied at the next restart or start, each
   * imported as soon as it is staged. `[]` removes them all; absent leaves
   * them untouched. Images come from the media catalogue
   * (`GET …/virtual-machines/{instance_id}/media-catalog`).
   */
  media?: VirtualMachineMediaDto[] | null | undefined;
  /**
   * The ports the guest serves, replacing the declared ones. Only declared
   * ports are reachable from the rest of the environment. Absent leaves the
   * declaration untouched; an empty list closes every port. Takes effect
   * within seconds, without a restart.
   */
  networkPorts?: VirtualMachinePortDto[] | null | undefined;
  placement?: PlacementEditDto | null | undefined;
  /**
   * Turn port forwarding on (`true`) or off (`false`) for this VM. Absent leaves it untouched. `true` is refused with 403
   * `PORT_FORWARD_DISABLED` while the platform keeps port forwarding off.
   */
  portForward?: boolean | null | undefined;
  /**
   * Set to `true` to detach the installation media of a VM installed from
   * an installer image. Takes effect at the next restart.
   */
  removeInstallMedia?: boolean | null | undefined;
  resources?: VirtualMachineResourcesPatch | null | undefined;
  /** Set to `true` to start the VM, `false` to stop it. */
  running?: boolean | null | undefined;
  /** User-defined tags. */
  tags?: string[] | null | undefined;
  volumeBackup?: VolumeBackupInput | null | undefined;
}

/** Converts `PatchVirtualMachineCrdRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const PatchVirtualMachineCrdRequestBodySerializer = {
  parse(json: any, path = "$"): PatchVirtualMachineCrdRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "boot_disk",
        "boot_order",
        "description",
        "egress",
        "media",
        "network_ports",
        "placement",
        "port_forward",
        "remove_install_media",
        "resources",
        "running",
        "tags",
        "volume_backup",
      ]),
      bootDisk:
        json["boot_disk"] != null
          ? VirtualMachineBootDiskPatchSerializer.parse(
              json["boot_disk"],
              decodePath(path, "boot_disk")
            )
          : json["boot_disk"],
      bootOrder:
        json["boot_order"] != null
          ? decodeList(
              json["boot_order"],
              path,
              "boot_order",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : json["boot_order"],
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      egress:
        json["egress"] != null
          ? WorkloadEgressSerializer.parse(json["egress"], decodePath(path, "egress"))
          : json["egress"],
      media:
        json["media"] != null
          ? decodeList(json["media"], path, "media", (item: any, p: string, i: number) =>
              VirtualMachineMediaDtoSerializer.parse(item, decodePath(p, i))
            )
          : json["media"],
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
      resources:
        json["resources"] != null
          ? VirtualMachineResourcesPatchSerializer.parse(
              json["resources"],
              decodePath(path, "resources")
            )
          : json["resources"],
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
        "bootDisk",
        "bootOrder",
        "description",
        "egress",
        "media",
        "networkPorts",
        "placement",
        "portForward",
        "removeInstallMedia",
        "resources",
        "running",
        "tags",
        "volumeBackup",
      ]),
      boot_disk:
        value.bootDisk != null
          ? VirtualMachineBootDiskPatchSerializer.serialize(value.bootDisk)
          : value.bootDisk,
      boot_order: value.bootOrder,
      description: value.description,
      egress:
        value.egress != null
          ? WorkloadEgressSerializer.serialize(value.egress)
          : value.egress,
      media:
        value.media != null
          ? value.media.map((item: any) =>
              VirtualMachineMediaDtoSerializer.serialize(item)
            )
          : value.media,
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
      resources:
        value.resources != null
          ? VirtualMachineResourcesPatchSerializer.serialize(value.resources)
          : value.resources,
      running: value.running,
      tags: value.tags,
      volume_backup:
        value.volumeBackup != null
          ? VolumeBackupInputSerializer.serialize(value.volumeBackup)
          : value.volumeBackup,
    };
  },
};
