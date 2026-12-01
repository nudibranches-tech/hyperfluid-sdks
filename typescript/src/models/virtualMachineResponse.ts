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
  type VirtualMachineDesktopResponse,
  VirtualMachineDesktopResponseSerializer,
} from "./virtualMachineDesktopResponse.js";
import {
  type VirtualMachineDiskDto,
  VirtualMachineDiskDtoSerializer,
} from "./virtualMachineDiskDto.js";
import {
  type VirtualMachineNetworkResponse,
  VirtualMachineNetworkResponseSerializer,
} from "./virtualMachineNetworkResponse.js";
import {
  type WorkloadPlacementView,
  WorkloadPlacementViewSerializer,
} from "./workloadPlacementView.js";

export interface VirtualMachineResponse {
  /**
   * Observed guest capabilities: which consoles are attached, whether the
   * guest agent is connected, and the guest OS when it reports one. `None`
   * until the operator has seen a `VirtualMachineInstance`.
   */
  capabilities?: unknown | undefined;
  conditions?: unknown | undefined;
  cpu: string;
  createdAt: Date;
  description?: string | null | undefined;
  desktop?: VirtualMachineDesktopResponse | null | undefined;
  disk: string;
  /**
   * The volumes attached as extra disks, in the order the operator reports
   * them. Always present: a VM with no data disk has an empty list.
   */
  disks: VirtualMachineDiskDto[];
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
  memory: string;
  name: string;
  network: VirtualMachineNetworkResponse;
  organizationId: string;
  phase?: string | null | undefined;
  placement?: WorkloadPlacementView | null | undefined;
  /**
   * Whether the owner turned port forwarding on for this VM
   * (`spec.portForward`, ADR-0062), as the operator last reported it.
   * Tunnels open only while the platform's rules allow them too. Absent
   * (an older console) reads as off.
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
        "capabilities",
        "conditions",
        "cpu",
        "created_at",
        "description",
        "desktop",
        "disk",
        "disks",
        "harbor_id",
        "id",
        "image_key",
        "image_source_ref",
        "import_progress",
        "install_media",
        "ip_address",
        "memory",
        "name",
        "network",
        "organization_id",
        "phase",
        "placement",
        "port_forward",
        "port_forward_allowed",
        "running",
        "slug",
        "tags",
        "updated_at",
        "user_data_secret_name",
        "vmi_name",
        "volume_backup_enabled",
        "volume_backup_target",
      ]),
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
      memory: decodeString(json["memory"], path, "memory"),
      name: decodeString(json["name"], path, "name"),
      network: VirtualMachineNetworkResponseSerializer.parse(
        json["network"],
        decodePath(path, "network")
      ),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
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
        "capabilities",
        "conditions",
        "cpu",
        "createdAt",
        "description",
        "desktop",
        "disk",
        "disks",
        "harborId",
        "id",
        "imageKey",
        "imageSourceRef",
        "importProgress",
        "installMedia",
        "ipAddress",
        "memory",
        "name",
        "network",
        "organizationId",
        "phase",
        "placement",
        "portForward",
        "portForwardAllowed",
        "running",
        "slug",
        "tags",
        "updatedAt",
        "userDataSecretName",
        "vmiName",
        "volumeBackupEnabled",
        "volumeBackupTarget",
      ]),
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
      memory: value.memory,
      name: value.name,
      network: VirtualMachineNetworkResponseSerializer.serialize(value.network),
      organization_id: value.organizationId,
      phase: value.phase,
      placement:
        value.placement != null
          ? WorkloadPlacementViewSerializer.serialize(value.placement)
          : value.placement,
      port_forward: value.portForward,
      port_forward_allowed: value.portForwardAllowed,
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
