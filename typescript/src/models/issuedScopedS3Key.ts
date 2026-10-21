// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodeString } from "../decode.js";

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
  parse(json: any, path = "$"): IssuedScopedS3Key {
    decodeObject(json, path);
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
      accessKeyId: decodeString(json["access_key_id"], path, "access_key_id"),
      endpoint: decodeString(json["endpoint"], path, "endpoint"),
      id: decodeString(json["id"], path, "id"),
      keyEpoch: decodeInteger(json["key_epoch"], path, "key_epoch"),
      permissions: decodeList(
        json["permissions"],
        path,
        "permissions",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      region: decodeString(json["region"], path, "region"),
      scopes: decodeList(
        json["scopes"],
        path,
        "scopes",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      secretAccessKey: decodeString(json["secret_access_key"], path, "secret_access_key"),
      serviceAccountClientId: decodeString(
        json["service_account_client_id"],
        path,
        "service_account_client_id"
      ),
      serviceAccountId: decodeString(
        json["service_account_id"],
        path,
        "service_account_id"
      ),
      tenant: decodeString(json["tenant"], path, "tenant"),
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
