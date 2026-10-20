// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface BackupTargetCrdSpecResponse {
  accessKeySecretName: string;
  destinationPath: string;
  endpointUrl: string;
  /**
   * Effective retention window in days — the spec value, or the platform
   * default when the spec leaves it unset.
   */
  retentionDays: number;
  secretAccessKeySecretName: string;
}

/** Converts `BackupTargetCrdSpecResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const BackupTargetCrdSpecResponseSerializer = {
  parse(json: any, path = "$"): BackupTargetCrdSpecResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "access_key_secret_name",
        "destination_path",
        "endpoint_url",
        "retention_days",
        "secret_access_key_secret_name",
      ]),
      accessKeySecretName: decodeString(
        json["access_key_secret_name"],
        path,
        "access_key_secret_name"
      ),
      destinationPath: decodeString(json["destination_path"], path, "destination_path"),
      endpointUrl: decodeString(json["endpoint_url"], path, "endpoint_url"),
      retentionDays: decodeInteger(json["retention_days"], path, "retention_days"),
      secretAccessKeySecretName: decodeString(
        json["secret_access_key_secret_name"],
        path,
        "secret_access_key_secret_name"
      ),
    };
  },

  serialize(value: BackupTargetCrdSpecResponse): any {
    return {
      ...extraProperties(value, [
        "accessKeySecretName",
        "destinationPath",
        "endpointUrl",
        "retentionDays",
        "secretAccessKeySecretName",
      ]),
      access_key_secret_name: value.accessKeySecretName,
      destination_path: value.destinationPath,
      endpoint_url: value.endpointUrl,
      retention_days: value.retentionDays,
      secret_access_key_secret_name: value.secretAccessKeySecretName,
    };
  },
};
