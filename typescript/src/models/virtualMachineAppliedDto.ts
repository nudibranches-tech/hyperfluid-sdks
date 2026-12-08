// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type VirtualMachineAppliedDiskDto,
  VirtualMachineAppliedDiskDtoSerializer,
} from "./virtualMachineAppliedDiskDto.js";
import {
  type VirtualMachineMediaDto,
  VirtualMachineMediaDtoSerializer,
} from "./virtualMachineMediaDto.js";
/**
 * The configuration the guest booted with (ADR-0079 §C8), as the operator
 * mirrors it in the CR's `status.applied`.
 */
export interface VirtualMachineAppliedDto {
  /** The volume the guest booted from instead of its root disk. */
  bootDisk?: string | null | undefined;
  bootOrder?: string[] | null | undefined;
  cpu: string;
  disk: string;
  disks: VirtualMachineAppliedDiskDto[];
  /**
   * Installer images only: whether the installation media is still
   * attached to the running guest.
   */
  installerAttached?: boolean | null | undefined;
  media: VirtualMachineMediaDto[];
  memory: string;
  rootDiskReleased: boolean;
}

/** Converts `VirtualMachineAppliedDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const VirtualMachineAppliedDtoSerializer = {
  parse(json: any, path = "$"): VirtualMachineAppliedDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "boot_disk",
        "boot_order",
        "cpu",
        "disk",
        "disks",
        "installer_attached",
        "media",
        "memory",
        "root_disk_released",
      ]),
      bootDisk:
        json["boot_disk"] != null
          ? decodeString(json["boot_disk"], path, "boot_disk")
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
      cpu: decodeString(json["cpu"], path, "cpu"),
      disk: decodeString(json["disk"], path, "disk"),
      disks: decodeList(json["disks"], path, "disks", (item: any, p: string, i: number) =>
        VirtualMachineAppliedDiskDtoSerializer.parse(item, decodePath(p, i))
      ),
      installerAttached:
        json["installer_attached"] != null
          ? decodeBoolean(json["installer_attached"], path, "installer_attached")
          : json["installer_attached"],
      media: decodeList(json["media"], path, "media", (item: any, p: string, i: number) =>
        VirtualMachineMediaDtoSerializer.parse(item, decodePath(p, i))
      ),
      memory: decodeString(json["memory"], path, "memory"),
      rootDiskReleased: decodeBoolean(
        json["root_disk_released"],
        path,
        "root_disk_released"
      ),
    };
  },

  serialize(value: VirtualMachineAppliedDto): any {
    return {
      ...extraProperties(value, [
        "bootDisk",
        "bootOrder",
        "cpu",
        "disk",
        "disks",
        "installerAttached",
        "media",
        "memory",
        "rootDiskReleased",
      ]),
      boot_disk: value.bootDisk,
      boot_order: value.bootOrder,
      cpu: value.cpu,
      disk: value.disk,
      disks: value.disks.map((item: any) =>
        VirtualMachineAppliedDiskDtoSerializer.serialize(item)
      ),
      installer_attached: value.installerAttached,
      media: value.media.map((item: any) =>
        VirtualMachineMediaDtoSerializer.serialize(item)
      ),
      memory: value.memory,
      root_disk_released: value.rootDiskReleased,
    };
  },
};
