// this file is @generated
import { extraProperties } from "../json.js";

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
  parse(json: any): IssuedS3Key {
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
      accessKeyId: json["access_key_id"],
      endpoint: json["endpoint"],
      id: json["id"],
      keyEpoch: json["key_epoch"],
      region: json["region"],
      secretAccessKey: json["secret_access_key"],
      tenant: json["tenant"],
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
