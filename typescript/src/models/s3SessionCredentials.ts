// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodeString } from "../decode.js";

export interface S3SessionCredentials {
  accessKeyId: string;
  endpoint: string;
  expiresAt?: Date | null | undefined;
  internalEndpoint: string;
  /**
   * SigV4 signs over the region: ours is the RGW zonegroup `api_name`
   * (`default`), not `us-east-1`. Wrong value fails every signature check.
   */
  region: string;
  secretAccessKey: string;
  sessionToken: string;
  tenant: string;
}

/** Converts `S3SessionCredentials` values from (`parse`) and to (`serialize`) their JSON form. */
export const S3SessionCredentialsSerializer = {
  parse(json: any, path = "$"): S3SessionCredentials {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "access_key_id",
        "endpoint",
        "expires_at",
        "internal_endpoint",
        "region",
        "secret_access_key",
        "session_token",
        "tenant",
      ]),
      accessKeyId: decodeString(json["access_key_id"], path, "access_key_id"),
      endpoint: decodeString(json["endpoint"], path, "endpoint"),
      expiresAt:
        json["expires_at"] != null
          ? decodeDateTime(json["expires_at"], path, "expires_at")
          : json["expires_at"],
      internalEndpoint: decodeString(
        json["internal_endpoint"],
        path,
        "internal_endpoint"
      ),
      region: decodeString(json["region"], path, "region"),
      secretAccessKey: decodeString(json["secret_access_key"], path, "secret_access_key"),
      sessionToken: decodeString(json["session_token"], path, "session_token"),
      tenant: decodeString(json["tenant"], path, "tenant"),
    };
  },

  serialize(value: S3SessionCredentials): any {
    return {
      ...extraProperties(value, [
        "accessKeyId",
        "endpoint",
        "expiresAt",
        "internalEndpoint",
        "region",
        "secretAccessKey",
        "sessionToken",
        "tenant",
      ]),
      access_key_id: value.accessKeyId,
      endpoint: value.endpoint,
      expires_at: value.expiresAt,
      internal_endpoint: value.internalEndpoint,
      region: value.region,
      secret_access_key: value.secretAccessKey,
      session_token: value.sessionToken,
      tenant: value.tenant,
    };
  },
};
