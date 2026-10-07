// this file is @generated
import { extraProperties } from "../json.js";

export interface IssuedScopedS3Key {
  accessKeyId: string;
  /** A long-lived key is only valid at the gateway; RGW answers `InvalidAccessKeyId`. */
  endpoint: string;
  id: string;
  keyEpoch: number;
  permissions: string[];
  region: string;
  scopes: string[];
  secretAccessKey: string;
  serviceAccountClientId: string;
  /**
   * The dedicated, customer-owned service account created to carry this key's
   * grants. Revoke the key, or delete this account, to end the credential.
   */
  serviceAccountId: string;
  tenant: string;
}

/** Converts `IssuedScopedS3Key` values from (`parse`) and to (`serialize`) their JSON form. */
export const IssuedScopedS3KeySerializer = {
  parse(json: any): IssuedScopedS3Key {
    return {
      ...extraProperties(json, [
        "access_key_id",
        "endpoint",
        "id",
        "key_epoch",
        "permissions",
        "region",
        "scopes",
        "secret_access_key",
        "service_account_client_id",
        "service_account_id",
        "tenant",
      ]),
      accessKeyId: json["access_key_id"],
      endpoint: json["endpoint"],
      id: json["id"],
      keyEpoch: json["key_epoch"],
      permissions: json["permissions"],
      region: json["region"],
      scopes: json["scopes"],
      secretAccessKey: json["secret_access_key"],
      serviceAccountClientId: json["service_account_client_id"],
      serviceAccountId: json["service_account_id"],
      tenant: json["tenant"],
    };
  },

  serialize(value: IssuedScopedS3Key): any {
    return {
      ...extraProperties(value, [
        "accessKeyId",
        "endpoint",
        "id",
        "keyEpoch",
        "permissions",
        "region",
        "scopes",
        "secretAccessKey",
        "serviceAccountClientId",
        "serviceAccountId",
        "tenant",
      ]),
      access_key_id: value.accessKeyId,
      endpoint: value.endpoint,
      id: value.id,
      key_epoch: value.keyEpoch,
      permissions: value.permissions,
      region: value.region,
      scopes: value.scopes,
      secret_access_key: value.secretAccessKey,
      service_account_client_id: value.serviceAccountClientId,
      service_account_id: value.serviceAccountId,
      tenant: value.tenant,
    };
  },
};
