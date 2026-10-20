// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface BucketCredentials {
  accessKey: string;
  endpoint: string;
  secretKey: string;
}

/** Converts `BucketCredentials` values from (`parse`) and to (`serialize`) their JSON form. */
export const BucketCredentialsSerializer = {
  parse(json: any, path = "$"): BucketCredentials {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["access_key", "endpoint", "secret_key"]),
      accessKey: decodeString(json["access_key"], path, "access_key"),
      endpoint: decodeString(json["endpoint"], path, "endpoint"),
      secretKey: decodeString(json["secret_key"], path, "secret_key"),
    };
  },

  serialize(value: BucketCredentials): any {
    return {
      ...extraProperties(value, ["accessKey", "endpoint", "secretKey"]),
      access_key: value.accessKey,
      endpoint: value.endpoint,
      secret_key: value.secretKey,
    };
  },
};
