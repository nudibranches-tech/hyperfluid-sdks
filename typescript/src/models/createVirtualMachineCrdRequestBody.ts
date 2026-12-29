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
  type CreateVirtualMachineDesktopBody,
  CreateVirtualMachineDesktopBodySerializer,
} from "./createVirtualMachineDesktopBody.js";
import {
  type VirtualMachinePortDto,
  VirtualMachinePortDtoSerializer,
} from "./virtualMachinePortDto.js";
import {
  type VolumeBackupInput,
  VolumeBackupInputSerializer,
} from "./volumeBackupInput.js";
import { type WorkloadEgress, WorkloadEgressSerializer } from "./workloadEgress.js";

export interface CreateVirtualMachineCrdRequestBody {
  /** Number of vCPUs, e.g. "2". */
  cpu: string;
  /** Optional description. */
  description?: string | null | undefined;
  desktop?: CreateVirtualMachineDesktopBody | null | undefined;
  /** Root disk size, e.g. "40Gi". */
  disk: string;
  egress?: WorkloadEgress | null | undefined;
  /** Object key of an enabled image of that source, from the image catalog. */
  imageKey: string;
  /** Name of the platform image source, from the image catalog. */
  imageSourceRef: string;
  /** Guest memory, e.g. "4Gi". */
  memory: string;
  /**
   * VM name, a DNS label of at most 60 characters. With a `vm-` prefix, it is
   * also the name the VM is reached by inside its environment.
   */
  name: string;
  /**
   * The ports the guest serves. Only declared ports are reachable from the
   * rest of the environment, and the VM gets a stable address
   * (`vm-<name>`). Absent or empty declares none: the VM is closed to its
   * environment until ports are declared.
   */
  networkPorts?: VirtualMachinePortDto[] | null | undefined;
  /**
   * The placement group to run in, `shared-pool` included.
   * Absent takes the defaults, resolved by the platform when the VM is
   * created and never written into the VM. A group that does not exist or
   * that the organization may not use is refused with 422
   * `PLACEMENT_GROUP_NOT_USABLE`; a root disk that could only land on
   * storage not serving the group with 422 `STORAGE_NOT_SERVING`.
   */
  placementGroup?: string | null | undefined;
  /**
   * Turn port forwarding on for this VM. Absent writes nothing
   * into the spec, which reads as off. `true` is refused with 403
   * `PORT_FORWARD_DISABLED` while the platform keeps port forwarding off.
   */
  portForward?: boolean | null | undefined;
  /**
   * The volume backend of the root disk. Absent lets the platform choose
   * (the environment, organization or platform default, else the cluster's
   * default storage class). Fixed at creation.
   */
  rootDiskVolumeBackend?: string | null | undefined;
  /** Whether the VM should be running after creation. */
  running?: boolean | undefined;
  /** User-defined tags. */
  tags?: string[] | undefined;
  /**
   * Name of a secret-manager entry holding cloud-init user-data. Consumed
   * once at first boot, so it cannot be changed afterwards.
   */
  userDataSecretName?: string | null | undefined;
  volumeBackup?: VolumeBackupInput | null | undefined;
}

/** Converts `CreateVirtualMachineCrdRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateVirtualMachineCrdRequestBodySerializer = {
  parse(json: any, path = "$"): CreateVirtualMachineCrdRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "cpu",
        "description",
        "desktop",
        "disk",
        "egress",
        "image_key",
        "image_source_ref",
        "memory",
        "name",
        "network_ports",
        "placement_group",
        "port_forward",
        "root_disk_volume_backend",
        "running",
        "tags",
        "user_data_secret_name",
        "volume_backup",
      ]),
      cpu: decodeString(json["cpu"], path, "cpu"),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      desktop:
        json["desktop"] != null
          ? CreateVirtualMachineDesktopBodySerializer.parse(
              json["desktop"],
              decodePath(path, "desktop")
            )
          : json["desktop"],
      disk: decodeString(json["disk"], path, "disk"),
      egress:
        json["egress"] != null
          ? WorkloadEgressSerializer.parse(json["egress"], decodePath(path, "egress"))
          : json["egress"],
      imageKey: decodeString(json["image_key"], path, "image_key"),
      imageSourceRef: decodeString(json["image_source_ref"], path, "image_source_ref"),
      memory: decodeString(json["memory"], path, "memory"),
      name: decodeString(json["name"], path, "name"),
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
      placementGroup:
        json["placement_group"] != null
          ? decodeString(json["placement_group"], path, "placement_group")
          : json["placement_group"],
      portForward:
        json["port_forward"] != null
          ? decodeBoolean(json["port_forward"], path, "port_forward")
          : json["port_forward"],
      rootDiskVolumeBackend:
        json["root_disk_volume_backend"] != null
          ? decodeString(
              json["root_disk_volume_backend"],
              path,
              "root_disk_volume_backend"
            )
          : json["root_disk_volume_backend"],
      running:
        json["running"] != null
          ? decodeBoolean(json["running"], path, "running")
          : undefined,
      tags:
        json["tags"] != null
          ? decodeList(json["tags"], path, "tags", (item: any, p: string, i: number) =>
              decodeString(item, p, i)
            )
          : undefined,
      userDataSecretName:
        json["user_data_secret_name"] != null
          ? decodeString(json["user_data_secret_name"], path, "user_data_secret_name")
          : json["user_data_secret_name"],
      volumeBackup:
        json["volume_backup"] != null
          ? VolumeBackupInputSerializer.parse(
              json["volume_backup"],
              decodePath(path, "volume_backup")
            )
          : json["volume_backup"],
    };
  },

  serialize(value: CreateVirtualMachineCrdRequestBody): any {
    return {
      ...extraProperties(value, [
        "cpu",
        "description",
        "desktop",
        "disk",
        "egress",
        "imageKey",
        "imageSourceRef",
        "memory",
        "name",
        "networkPorts",
        "placementGroup",
        "portForward",
        "rootDiskVolumeBackend",
        "running",
        "tags",
        "userDataSecretName",
        "volumeBackup",
      ]),
      cpu: value.cpu,
      description: value.description,
      desktop:
        value.desktop != null
          ? CreateVirtualMachineDesktopBodySerializer.serialize(value.desktop)
          : value.desktop,
      disk: value.disk,
      egress:
        value.egress != null
          ? WorkloadEgressSerializer.serialize(value.egress)
          : value.egress,
      image_key: value.imageKey,
      image_source_ref: value.imageSourceRef,
      memory: value.memory,
      name: value.name,
      network_ports:
        value.networkPorts != null
          ? value.networkPorts.map((item: any) =>
              VirtualMachinePortDtoSerializer.serialize(item)
            )
          : value.networkPorts,
      placement_group: value.placementGroup,
      port_forward: value.portForward,
      root_disk_volume_backend: value.rootDiskVolumeBackend,
      running: value.running,
      tags: value.tags,
      user_data_secret_name: value.userDataSecretName,
      volume_backup:
        value.volumeBackup != null
          ? VolumeBackupInputSerializer.serialize(value.volumeBackup)
          : value.volumeBackup,
    };
  },
};
