// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type SecretRef, SecretRefSerializer } from "./secretRef.js";
/**
 * [`GDriveSourceConfig`], loosened for an update: the credential pair is
 * optional (omit both to keep the existing one) instead of exactly one being
 * required.
 */
export interface UpdateGDriveSourceConfig {
  /** Optional folder prefix within the bucket */
  prefix?: string | null | undefined;
  /**
   * A new private key, as a literal PEM. Mutually exclusive with
   * `private_key_secret`; omit both to keep the key this connector already
   * has.
   */
  privateKey?: string | null | undefined;
  privateKeySecret?: SecretRef | null | undefined;
  /** Service account email for GDrive connector authentication */
  serviceAccountEmail: string;
  sharedDriveId?: string | null | undefined;
}

/** Converts `UpdateGDriveSourceConfig` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateGDriveSourceConfigSerializer = {
  parse(json: any, path = "$"): UpdateGDriveSourceConfig {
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

  serialize(value: UpdateGDriveSourceConfig): any {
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
