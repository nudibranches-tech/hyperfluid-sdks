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
  type VirtualMachinePortDto,
  VirtualMachinePortDtoSerializer,
} from "./virtualMachinePortDto.js";
import {
  type VolumeBackupInput,
  VolumeBackupInputSerializer,
} from "./volumeBackupInput.js";

export interface CreateVirtualMachineCrdRequestBody {
  /** Number of vCPUs, e.g. "2". */
  cpu: string;
  /** Optional description (DB-only). */
  description?: string | null | undefined;
  /** Root disk size, e.g. "40Gi". */
  disk: string;
  /** Object key of an enabled image of that source, from the image catalog. */
  imageKey: string;
  /** Name of the platform image source, from the image catalog. */
  imageSourceRef: string;
  /** Guest memory, e.g. "4Gi". */
  memory: string;
  /**
   * VM name, used as the CRD metadata.name and, with a `vm-` prefix, as the
   * name of its in-environment Service. Must be a DNS label of at most 60
   * characters.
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
   * Turn port forwarding on for this VM (ADR-0062). Absent writes nothing
   * into the spec, which reads as off. `true` is refused with 403
   * `PORT_FORWARD_DISABLED` while the platform keeps port forwarding off.
   */
  portForward?: boolean | null | undefined;
  /** Whether the VM should be running after creation. */
  running?: boolean | undefined;
  /** User-defined tags (DB-only). */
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
        "disk",
        "image_key",
        "image_source_ref",
        "memory",
        "name",
        "network_ports",
        "port_forward",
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
      disk: decodeString(json["disk"], path, "disk"),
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
      portForward:
        json["port_forward"] != null
          ? decodeBoolean(json["port_forward"], path, "port_forward")
          : json["port_forward"],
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
        "disk",
        "imageKey",
        "imageSourceRef",
        "memory",
        "name",
        "networkPorts",
        "portForward",
        "running",
        "tags",
        "userDataSecretName",
        "volumeBackup",
      ]),
      cpu: value.cpu,
      description: value.description,
      disk: value.disk,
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
      port_forward: value.portForward,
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
