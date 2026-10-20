// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeList, decodeObject, decodeString } from "../decode.js";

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
  /** VM name, used as the CRD metadata.name. Must be a valid DNS label. */
  name: string;
  /** Whether the VM should be running after creation. */
  running?: boolean | undefined;
  /** User-defined tags (DB-only). */
  tags?: string[] | undefined;
  /**
   * Name of a secret-manager entry holding cloud-init user-data. Consumed
   * once at first boot, so it cannot be changed afterwards.
   */
  userDataSecretName?: string | null | undefined;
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
        "running",
        "tags",
        "user_data_secret_name",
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
        "running",
        "tags",
        "userDataSecretName",
      ]),
      cpu: value.cpu,
      description: value.description,
      disk: value.disk,
      image_key: value.imageKey,
      image_source_ref: value.imageSourceRef,
      memory: value.memory,
      name: value.name,
      running: value.running,
      tags: value.tags,
      user_data_secret_name: value.userDataSecretName,
    };
  },
};
