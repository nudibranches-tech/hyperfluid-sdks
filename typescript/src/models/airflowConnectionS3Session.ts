// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
/**
 * A short-lived object-store credential for one bucket connection.
 *
 * `endpoint` is the IN-CLUSTER gateway address: a session authenticates at the
 * gateway that minted it and nowhere else, and the only caller of this route
 * runs inside the cluster.
 */
export interface AirflowConnectionS3Session {
  accessKeyId: string;
  endpoint: string;
  expiresAt?: Date | null | undefined;
  /**
   * SigV4 signs over the region: ours is the RGW zonegroup `api_name`
   * (`default`), not `us-east-1`.
   */
  region: string;
  secretAccessKey: string;
  sessionToken: string;
}

/** Converts `AirflowConnectionS3Session` values from (`parse`) and to (`serialize`) their JSON form. */
export const AirflowConnectionS3SessionSerializer = {
  parse(json: any): AirflowConnectionS3Session {
    return {
      ...extraProperties(json, [
        "access_key_id",
        "endpoint",
        "expires_at",
        "region",
        "secret_access_key",
        "session_token",
      ]),
      accessKeyId: json["access_key_id"],
      endpoint: json["endpoint"],
      expiresAt:
        json["expires_at"] != null
          ? parseDateTime(json["expires_at"])
          : json["expires_at"],
      region: json["region"],
      secretAccessKey: json["secret_access_key"],
      sessionToken: json["session_token"],
    };
  },

  serialize(value: AirflowConnectionS3Session): any {
    return {
      ...extraProperties(value, [
        "accessKeyId",
        "endpoint",
        "expiresAt",
        "region",
        "secretAccessKey",
        "sessionToken",
      ]),
      access_key_id: value.accessKeyId,
      endpoint: value.endpoint,
      expires_at: value.expiresAt,
      region: value.region,
      secret_access_key: value.secretAccessKey,
      session_token: value.sessionToken,
    };
  },
};
