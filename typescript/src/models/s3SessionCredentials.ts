// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";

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
  parse(json: any): S3SessionCredentials {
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
      accessKeyId: json["access_key_id"],
      endpoint: json["endpoint"],
      expiresAt:
        json["expires_at"] != null
          ? parseDateTime(json["expires_at"])
          : json["expires_at"],
      internalEndpoint: json["internal_endpoint"],
      region: json["region"],
      secretAccessKey: json["secret_access_key"],
      sessionToken: json["session_token"],
      tenant: json["tenant"],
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
