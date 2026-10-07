// this file is @generated
import { extraProperties } from "../json.js";

export interface BucketCredentials {
  accessKey: string;
  endpoint: string;
  secretKey: string;
}

/** Converts `BucketCredentials` values from (`parse`) and to (`serialize`) their JSON form. */
export const BucketCredentialsSerializer = {
  parse(json: any): BucketCredentials {
    return {
      ...extraProperties(json, ["access_key", "endpoint", "secret_key"]),
      accessKey: json["access_key"],
      endpoint: json["endpoint"],
      secretKey: json["secret_key"],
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
