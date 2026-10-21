// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface IssuedS3Key {
  accessKeyId: string;
  /**
   * A long-lived key is only valid at the gateway; presenting it to RGW
   * answers `InvalidAccessKeyId`.
   */
  endpoint: string;
  id: string;
  keyEpoch: number;
  region: string;
  secretAccessKey: string;
  tenant: string;
}

/** Converts `IssuedS3Key` values from (`parse`) and to (`serialize`) their JSON form. */
export const IssuedS3KeySerializer = {
  parse(json: any, path = "$"): IssuedS3Key {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "access_key_id",
        "endpoint",
        "id",
        "key_epoch",
        "region",
        "secret_access_key",
        "tenant",
      ]),
      accessKeyId: decodeString(json["access_key_id"], path, "access_key_id"),
      endpoint: decodeString(json["endpoint"], path, "endpoint"),
      id: decodeString(json["id"], path, "id"),
      keyEpoch: decodeInteger(json["key_epoch"], path, "key_epoch"),
      region: decodeString(json["region"], path, "region"),
      secretAccessKey: decodeString(json["secret_access_key"], path, "secret_access_key"),
      tenant: decodeString(json["tenant"], path, "tenant"),
    };
  },

  serialize(value: IssuedS3Key): any {
    return {
      ...extraProperties(value, [
        "accessKeyId",
        "endpoint",
        "id",
        "keyEpoch",
        "region",
        "secretAccessKey",
        "tenant",
      ]),
      access_key_id: value.accessKeyId,
      endpoint: value.endpoint,
      id: value.id,
      key_epoch: value.keyEpoch,
      region: value.region,
      secret_access_key: value.secretAccessKey,
      tenant: value.tenant,
    };
  },
};
