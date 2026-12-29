// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type InstallMedia, InstallMediaSerializer } from "./installMedia.js";
import {
  type VirtualMachineAppliedDto,
  VirtualMachineAppliedDtoSerializer,
} from "./virtualMachineAppliedDto.js";
import {
  type VirtualMachineDesktopResponse,
  VirtualMachineDesktopResponseSerializer,
} from "./virtualMachineDesktopResponse.js";
import {
  type VirtualMachineDiskDto,
  VirtualMachineDiskDtoSerializer,
} from "./virtualMachineDiskDto.js";
import {
  type VirtualMachineMediaDto,
  VirtualMachineMediaDtoSerializer,
} from "./virtualMachineMediaDto.js";
import {
  type VirtualMachineNetworkResponse,
  VirtualMachineNetworkResponseSerializer,
} from "./virtualMachineNetworkResponse.js";
import { type WorkloadEgress, WorkloadEgressSerializer } from "./workloadEgress.js";
import {
  type WorkloadEgressStatus,
  WorkloadEgressStatusSerializer,
} from "./workloadEgressStatus.js";
import {
  type WorkloadPlacementView,
  WorkloadPlacementViewSerializer,
} from "./workloadPlacementView.js";

export interface VirtualMachineResponse {
  applied?: VirtualMachineAppliedDto | null | undefined;
  /**
   * The volume the virtual machine asks to boot from instead of its root disk (`spec.bootDisk`),
   * applied at the next restart. Set by the single-VM read only; absent means the root disk.
   */
  bootDisk?: string | null | undefined;
  /**
   * The boot order the virtual machine asks for (`spec.bootOrder`),
   * applied at the next restart. Set by the single-VM read only; absent
   * means the built-in order.
   */
  bootOrder?: string[] | null | undefined;
  /**
   * Observed guest capabilities: which consoles are attached, whether the
   * guest agent is connected, and the guest OS when it reports one. Absent
   * until the platform has seen a `VirtualMachineInstance`.
   */
  capabilities?: unknown | undefined;
  conditions?: unknown | undefined;
  cpu: string;
  createdAt: Date;
  description?: string | null | undefined;
  desktop?: VirtualMachineDesktopResponse | null | undefined;
  disk: string;
  /**
   * The volumes attached as extra disks, in the order the platform reports
   * them. Always present: a VM with no data disk has an empty list.
   */
  disks: VirtualMachineDiskDto[];
  egress?: WorkloadEgress | null | undefined;
  egressStatus?: WorkloadEgressStatus | null | undefined;
  harborId: string;
  id: string;
  imageKey: string;
  imageSourceRef: string;
  /**
   * Percentage of the root disk imported so far; present only while the
   * import runs.
   */
  importProgress?: number | null | undefined;
  installMedia?: (InstallMedia | (string & {})) | null | undefined;
  ipAddress?: string | null | undefined;
  /**
   * The ISO images the virtual machine asks for as CD-ROMs (`spec.media`),
   * applied at the next restart. Set by the single-VM read only.
   */
  media?: VirtualMachineMediaDto[] | null | undefined;
  memory: string;
  name: string;
  network: VirtualMachineNetworkResponse;
  organizationId: string;
  /**
   * Whether the virtual machine has changes only a restart applies (its
   * `RestartRequired` condition is True; the reason says which kind).
   * Absent from an older console.
   */
  pendingRestart?: boolean | null | undefined;
  phase?: string | null | undefined;
  placement?: WorkloadPlacementView | null | undefined;
  /**
   * Whether the owner turned port forwarding on for this VM (`spec.portForward`), as the
   * platform last reported it. Tunnels open only while the platform's rules allow them too.
   * Absent reads as off.
   */
  portForward?: boolean | undefined;
  /**
   * Whether the platform allows port forwarding for this VM's organization:
   * the effective `virtual_machines_port_forward` security rule, which folds
   * in the platform-wide `port_forward` rule and the availability. Off means
   * a platform administrator must allow it before the owner's flag
   * (`port_forward`) can take effect. Read-only, never accepted as input.
   * An older console does not send it.
   */
  portForwardAllowed?: boolean | undefined;
  /**
   * Whether the root disk was handed over to a volume (`spec.rootDisk.released`). Set by the
   * single-VM read only; absent means the virtual machine still owns its root disk.
   */
  rootDiskReleased?: boolean | null | undefined;
  running: boolean;
  slug: string;
  tags: string[];
  updatedAt: Date;
  userDataSecretName?: string | null | undefined;
  vmiName?: string | null | undefined;
  /**
   * Whether the root disk is backed up (`spec.volumeBackup`). Set by the single-VM read only;
   * `null` elsewhere or when the resource could not be read.
   */
  volumeBackupEnabled?: boolean | null | undefined;
  /** The backup target (its name) the root disk's points go to, `null` for the platform's. */
  volumeBackupTarget?: string | null | undefined;
}

/** Converts `VirtualMachineResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const VirtualMachineResponseSerializer = {
  parse(json: any, path = "$"): VirtualMachineResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "applied",
        "boot_disk",
        "boot_order",
        "capabilities",
        "conditions",
        "cpu",
        "created_at",
        "description",
        "desktop",
        "disk",
        "disks",
        "egress",
        "egress_status",
        "harbor_id",
        "id",
        "image_key",
        "image_source_ref",
        "import_progress",
        "install_media",
        "ip_address",
        "media",
        "memory",
        "name",
        "network",
        "organization_id",
        "pending_restart",
        "phase",
        "placement",
        "port_forward",
        "port_forward_allowed",
        "root_disk_released",
        "running",
        "slug",
        "tags",
        "updated_at",
        "user_data_secret_name",
        "vmi_name",
        "volume_backup_enabled",
        "volume_backup_target",
      ]),
      applied:
        json["applied"] != null
          ? VirtualMachineAppliedDtoSerializer.parse(
              json["applied"],
              decodePath(path, "applied")
            )
          : json["applied"],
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
      capabilities: json["capabilities"],
      conditions: json["conditions"],
      cpu: decodeString(json["cpu"], path, "cpu"),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      desktop:
        json["desktop"] != null
          ? VirtualMachineDesktopResponseSerializer.parse(
              json["desktop"],
              decodePath(path, "desktop")
            )
          : json["desktop"],
      disk: decodeString(json["disk"], path, "disk"),
      disks: decodeList(json["disks"], path, "disks", (item: any, p: string, i: number) =>
        VirtualMachineDiskDtoSerializer.parse(item, decodePath(p, i))
      ),
      egress:
        json["egress"] != null
          ? WorkloadEgressSerializer.parse(json["egress"], decodePath(path, "egress"))
          : json["egress"],
      egressStatus:
        json["egress_status"] != null
          ? WorkloadEgressStatusSerializer.parse(
              json["egress_status"],
              decodePath(path, "egress_status")
            )
          : json["egress_status"],
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      id: decodeString(json["id"], path, "id"),
      imageKey: decodeString(json["image_key"], path, "image_key"),
      imageSourceRef: decodeString(json["image_source_ref"], path, "image_source_ref"),
      importProgress:
        json["import_progress"] != null
          ? decodeInteger(json["import_progress"], path, "import_progress")
          : json["import_progress"],
      installMedia:
        json["install_media"] != null
          ? InstallMediaSerializer.parse(
              json["install_media"],
              decodePath(path, "install_media")
            )
          : json["install_media"],
      ipAddress:
        json["ip_address"] != null
          ? decodeString(json["ip_address"], path, "ip_address")
          : json["ip_address"],
      media:
        json["media"] != null
          ? decodeList(json["media"], path, "media", (item: any, p: string, i: number) =>
              VirtualMachineMediaDtoSerializer.parse(item, decodePath(p, i))
            )
          : json["media"],
      memory: decodeString(json["memory"], path, "memory"),
      name: decodeString(json["name"], path, "name"),
      network: VirtualMachineNetworkResponseSerializer.parse(
        json["network"],
        decodePath(path, "network")
      ),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      pendingRestart:
        json["pending_restart"] != null
          ? decodeBoolean(json["pending_restart"], path, "pending_restart")
          : json["pending_restart"],
      phase:
        json["phase"] != null
          ? decodeString(json["phase"], path, "phase")
          : json["phase"],
      placement:
        json["placement"] != null
          ? WorkloadPlacementViewSerializer.parse(
              json["placement"],
              decodePath(path, "placement")
            )
          : json["placement"],
      portForward:
        json["port_forward"] != null
          ? decodeBoolean(json["port_forward"], path, "port_forward")
          : undefined,
      portForwardAllowed:
        json["port_forward_allowed"] != null
          ? decodeBoolean(json["port_forward_allowed"], path, "port_forward_allowed")
          : undefined,
      rootDiskReleased:
        json["root_disk_released"] != null
          ? decodeBoolean(json["root_disk_released"], path, "root_disk_released")
          : json["root_disk_released"],
      running: decodeBoolean(json["running"], path, "running"),
      slug: decodeString(json["slug"], path, "slug"),
      tags: decodeList(json["tags"], path, "tags", (item: any, p: string, i: number) =>
        decodeString(item, p, i)
      ),
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
      userDataSecretName:
        json["user_data_secret_name"] != null
          ? decodeString(json["user_data_secret_name"], path, "user_data_secret_name")
          : json["user_data_secret_name"],
      vmiName:
        json["vmi_name"] != null
          ? decodeString(json["vmi_name"], path, "vmi_name")
          : json["vmi_name"],
      volumeBackupEnabled:
        json["volume_backup_enabled"] != null
          ? decodeBoolean(json["volume_backup_enabled"], path, "volume_backup_enabled")
          : json["volume_backup_enabled"],
      volumeBackupTarget:
        json["volume_backup_target"] != null
          ? decodeString(json["volume_backup_target"], path, "volume_backup_target")
          : json["volume_backup_target"],
    };
  },

  serialize(value: VirtualMachineResponse): any {
    return {
      ...extraProperties(value, [
        "applied",
        "bootDisk",
        "bootOrder",
        "capabilities",
        "conditions",
        "cpu",
        "createdAt",
        "description",
        "desktop",
        "disk",
        "disks",
        "egress",
        "egressStatus",
        "harborId",
        "id",
        "imageKey",
        "imageSourceRef",
        "importProgress",
        "installMedia",
        "ipAddress",
        "media",
        "memory",
        "name",
        "network",
        "organizationId",
        "pendingRestart",
        "phase",
        "placement",
        "portForward",
        "portForwardAllowed",
        "rootDiskReleased",
        "running",
        "slug",
        "tags",
        "updatedAt",
        "userDataSecretName",
        "vmiName",
        "volumeBackupEnabled",
        "volumeBackupTarget",
      ]),
      applied:
        value.applied != null
          ? VirtualMachineAppliedDtoSerializer.serialize(value.applied)
          : value.applied,
      boot_disk: value.bootDisk,
      boot_order: value.bootOrder,
      capabilities: value.capabilities,
      conditions: value.conditions,
      cpu: value.cpu,
      created_at: value.createdAt,
      description: value.description,
      desktop:
        value.desktop != null
          ? VirtualMachineDesktopResponseSerializer.serialize(value.desktop)
          : value.desktop,
      disk: value.disk,
      disks: value.disks.map((item: any) =>
        VirtualMachineDiskDtoSerializer.serialize(item)
      ),
      egress:
        value.egress != null
          ? WorkloadEgressSerializer.serialize(value.egress)
          : value.egress,
      egress_status:
        value.egressStatus != null
          ? WorkloadEgressStatusSerializer.serialize(value.egressStatus)
          : value.egressStatus,
      harbor_id: value.harborId,
      id: value.id,
      image_key: value.imageKey,
      image_source_ref: value.imageSourceRef,
      import_progress: value.importProgress,
      install_media:
        value.installMedia != null
          ? InstallMediaSerializer.serialize(value.installMedia)
          : value.installMedia,
      ip_address: value.ipAddress,
      media:
        value.media != null
          ? value.media.map((item: any) =>
              VirtualMachineMediaDtoSerializer.serialize(item)
            )
          : value.media,
      memory: value.memory,
      name: value.name,
      network: VirtualMachineNetworkResponseSerializer.serialize(value.network),
      organization_id: value.organizationId,
      pending_restart: value.pendingRestart,
      phase: value.phase,
      placement:
        value.placement != null
          ? WorkloadPlacementViewSerializer.serialize(value.placement)
          : value.placement,
      port_forward: value.portForward,
      port_forward_allowed: value.portForwardAllowed,
      root_disk_released: value.rootDiskReleased,
      running: value.running,
      slug: value.slug,
      tags: value.tags,
      updated_at: value.updatedAt,
      user_data_secret_name: value.userDataSecretName,
      vmi_name: value.vmiName,
      volume_backup_enabled: value.volumeBackupEnabled,
      volume_backup_target: value.volumeBackupTarget,
    };
  },
};
