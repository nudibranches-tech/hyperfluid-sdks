// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodeString } from "../decode.js";

export interface PatchBackupTargetCrdRequestBody {
  accessKeySecretName?: string | null | undefined;
  description?: string | null | undefined;
  destinationPath?: string | null | undefined;
  endpointUrl?: string | null | undefined;
  /** Days of backups and WAL archives to keep before expiring them, 1..=35. */
  retentionDays?: number | null | undefined;
  secretAccessKeySecretName?: string | null | undefined;
  tags?: string[] | null | undefined;
}

/** Converts `PatchBackupTargetCrdRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const PatchBackupTargetCrdRequestBodySerializer = {
  parse(json: any, path = "$"): PatchBackupTargetCrdRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "access_key_secret_name",
        "description",
        "destination_path",
        "endpoint_url",
        "retention_days",
        "secret_access_key_secret_name",
        "tags",
      ]),
      accessKeySecretName:
        json["access_key_secret_name"] != null
          ? decodeString(json["access_key_secret_name"], path, "access_key_secret_name")
          : json["access_key_secret_name"],
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      destinationPath:
        json["destination_path"] != null
          ? decodeString(json["destination_path"], path, "destination_path")
          : json["destination_path"],
      endpointUrl:
        json["endpoint_url"] != null
          ? decodeString(json["endpoint_url"], path, "endpoint_url")
          : json["endpoint_url"],
      retentionDays:
        json["retention_days"] != null
          ? decodeInteger(json["retention_days"], path, "retention_days")
          : json["retention_days"],
      secretAccessKeySecretName:
        json["secret_access_key_secret_name"] != null
          ? decodeString(
              json["secret_access_key_secret_name"],
              path,
              "secret_access_key_secret_name"
            )
          : json["secret_access_key_secret_name"],
      tags:
        json["tags"] != null
          ? decodeList(json["tags"], path, "tags", (item: any, p: string, i: number) =>
              decodeString(item, p, i)
            )
          : json["tags"],
    };
  },

  serialize(value: PatchBackupTargetCrdRequestBody): any {
    return {
      ...extraProperties(value, [
        "accessKeySecretName",
        "description",
        "destinationPath",
        "endpointUrl",
        "retentionDays",
        "secretAccessKeySecretName",
        "tags",
      ]),
      access_key_secret_name: value.accessKeySecretName,
      description: value.description,
      destination_path: value.destinationPath,
      endpoint_url: value.endpointUrl,
      retention_days: value.retentionDays,
      secret_access_key_secret_name: value.secretAccessKeySecretName,
      tags: value.tags,
    };
  },
};
