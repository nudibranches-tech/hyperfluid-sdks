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
  type VirtualMachineNetworkResponse,
  VirtualMachineNetworkResponseSerializer,
} from "./virtualMachineNetworkResponse.js";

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
  disk: string;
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
  running: boolean;
  slug: string;
  tags: string[];
  updatedAt: Date;
  userDataSecretName?: string | null | undefined;
  vmiName?: string | null | undefined;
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
        "disk",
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
        "running",
        "slug",
        "tags",
        "updated_at",
        "user_data_secret_name",
        "vmi_name",
      ]),
      capabilities: json["capabilities"],
      conditions: json["conditions"],
      cpu: decodeString(json["cpu"], path, "cpu"),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      disk: decodeString(json["disk"], path, "disk"),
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
        "disk",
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
        "running",
        "slug",
        "tags",
        "updatedAt",
        "userDataSecretName",
        "vmiName",
      ]),
      capabilities: value.capabilities,
      conditions: value.conditions,
      cpu: value.cpu,
      created_at: value.createdAt,
      description: value.description,
      disk: value.disk,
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
      running: value.running,
      slug: value.slug,
      tags: value.tags,
      updated_at: value.updatedAt,
      user_data_secret_name: value.userDataSecretName,
      vmi_name: value.vmiName,
    };
  },
};
