// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type SecretRef, SecretRefSerializer } from "./secretRef.js";
/** GDrive source configuration */
export interface GDriveSourceConfig {
  /** Optional folder prefix within the bucket */
  prefix?: string | null | undefined;
  /**
   * The service account's PEM-encoded private key, as a literal.
   *
   * Optional since #4002: a caller may send `private_key_secret` instead, and
   * exactly one of the two is required. It stays a plain string so every
   * client written before the secret form keeps working unchanged — and it
   * remains the only form an already-created pipeline has.
   */
  privateKey?: string | null | undefined;
  privateKeySecret?: SecretRef | null | undefined;
  /** Service account email for GDrive connector authentication */
  serviceAccountEmail: string;
  sharedDriveId?: string | null | undefined;
}

/** Converts `GDriveSourceConfig` values from (`parse`) and to (`serialize`) their JSON form. */
export const GDriveSourceConfigSerializer = {
  parse(json: any, path = "$"): GDriveSourceConfig {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "prefix",
        "private_key",
        "private_key_secret",
        "service_account_email",
        "shared_drive_id",
      ]),
      prefix:
        json["prefix"] != null
          ? decodeString(json["prefix"], path, "prefix")
          : json["prefix"],
      privateKey:
        json["private_key"] != null
          ? decodeString(json["private_key"], path, "private_key")
          : json["private_key"],
      privateKeySecret:
        json["private_key_secret"] != null
          ? SecretRefSerializer.parse(
              json["private_key_secret"],
              decodePath(path, "private_key_secret")
            )
          : json["private_key_secret"],
      serviceAccountEmail: decodeString(
        json["service_account_email"],
        path,
        "service_account_email"
      ),
      sharedDriveId:
        json["shared_drive_id"] != null
          ? decodeString(json["shared_drive_id"], path, "shared_drive_id")
          : json["shared_drive_id"],
    };
  },

  serialize(value: GDriveSourceConfig): any {
    return {
      ...extraProperties(value, [
        "prefix",
        "privateKey",
        "privateKeySecret",
        "serviceAccountEmail",
        "sharedDriveId",
      ]),
      prefix: value.prefix,
      private_key: value.privateKey,
      private_key_secret:
        value.privateKeySecret != null
          ? SecretRefSerializer.serialize(value.privateKeySecret)
          : value.privateKeySecret,
      service_account_email: value.serviceAccountEmail,
      shared_drive_id: value.sharedDriveId,
    };
  },
};
