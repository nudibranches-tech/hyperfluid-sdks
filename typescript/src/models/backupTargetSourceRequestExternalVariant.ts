// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * Caller supplies a fully-formed S3 endpoint and pre-existing
 * control-plane secrets. Used for external backends (AWS, etc.).
 */
export interface BackupTargetSourceRequestExternalVariant {
  /** Name of the control-plane secret holding the S3 access key id. */
  accessKeySecretName: string;
  /** Bucket + prefix (e.g. "s3://backups/"). */
  destinationPath: string;
  /** S3-compatible endpoint URL (e.g. "https://s3.eu-west-3.amazonaws.com"). */
  endpointUrl: string;
  mode: "external";
  /** Name of the control-plane secret holding the S3 secret access key. */
  secretAccessKeySecretName: string;
}

/** Converts `BackupTargetSourceRequestExternalVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const BackupTargetSourceRequestExternalVariantSerializer = {
  parse(json: any, path = "$"): BackupTargetSourceRequestExternalVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "access_key_secret_name",
        "destination_path",
        "endpoint_url",
        "mode",
        "secret_access_key_secret_name",
      ]),
      accessKeySecretName: decodeString(
        json["access_key_secret_name"],
        path,
        "access_key_secret_name"
      ),
      destinationPath: decodeString(json["destination_path"], path, "destination_path"),
      endpointUrl: decodeString(json["endpoint_url"], path, "endpoint_url"),
      mode:
        json["mode"] != null
          ? (decodeString(json["mode"], path, "mode") as "external")
          : "external",
      secretAccessKeySecretName: decodeString(
        json["secret_access_key_secret_name"],
        path,
        "secret_access_key_secret_name"
      ),
    };
  },

  serialize(value: BackupTargetSourceRequestExternalVariant): any {
    return {
      ...extraProperties(value, [
        "accessKeySecretName",
        "destinationPath",
        "endpointUrl",
        "mode",
        "secretAccessKeySecretName",
      ]),
      access_key_secret_name: value.accessKeySecretName,
      destination_path: value.destinationPath,
      endpoint_url: value.endpointUrl,
      mode: value.mode ?? "external",
      secret_access_key_secret_name: value.secretAccessKeySecretName,
    };
  },
};
