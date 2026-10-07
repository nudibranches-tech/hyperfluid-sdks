// this file is @generated
import { extraProperties } from "../json.js";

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
  parse(json: any): BackupTargetCrdSpecResponse {
    return {
      ...extraProperties(json, [
        "access_key_secret_name",
        "destination_path",
        "endpoint_url",
        "retention_days",
        "secret_access_key_secret_name",
      ]),
      accessKeySecretName: json["access_key_secret_name"],
      destinationPath: json["destination_path"],
      endpointUrl: json["endpoint_url"],
      retentionDays: json["retention_days"],
      secretAccessKeySecretName: json["secret_access_key_secret_name"],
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
