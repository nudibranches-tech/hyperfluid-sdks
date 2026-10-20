// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * Never add `SecretAccessKey` or `SessionToken` here — the same line
 * `outbound::sts_service::redact::SECRET_ELEMENTS` draws.
 */
export interface S3GatewaySessionIssuedLog {
  accessKeyId: string;
  endpoint: string;
  /** RFC 3339 UTC, as reported by the gateway. */
  expiresAt?: string | null | undefined;
  /** `user` or `service_account`, spelled exactly as the gateway spells them. */
  principalType: string;
  /**
   * The harbor slug, named `resource_id` so the audit-log API's existing `resource_id`
   * filter (`event->'data'->>'resource_id'`) reaches this event.
   */
  resourceId: string;
  /**
   * The prefixed bundle subject key (`user:<oidc sub>` / `sa:<keycloak client id>`),
   * as the gateway's decision records key it.
   */
  subjectKey: string;
  tenant: string;
}

/** Converts `S3GatewaySessionIssuedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const S3GatewaySessionIssuedLogSerializer = {
  parse(json: any, path = "$"): S3GatewaySessionIssuedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "access_key_id",
        "endpoint",
        "expires_at",
        "principal_type",
        "resource_id",
        "subject_key",
        "tenant",
      ]),
      accessKeyId: decodeString(json["access_key_id"], path, "access_key_id"),
      endpoint: decodeString(json["endpoint"], path, "endpoint"),
      expiresAt:
        json["expires_at"] != null
          ? decodeString(json["expires_at"], path, "expires_at")
          : json["expires_at"],
      principalType: decodeString(json["principal_type"], path, "principal_type"),
      resourceId: decodeString(json["resource_id"], path, "resource_id"),
      subjectKey: decodeString(json["subject_key"], path, "subject_key"),
      tenant: decodeString(json["tenant"], path, "tenant"),
    };
  },

  serialize(value: S3GatewaySessionIssuedLog): any {
    return {
      ...extraProperties(value, [
        "accessKeyId",
        "endpoint",
        "expiresAt",
        "principalType",
        "resourceId",
        "subjectKey",
        "tenant",
      ]),
      access_key_id: value.accessKeyId,
      endpoint: value.endpoint,
      expires_at: value.expiresAt,
      principal_type: value.principalType,
      resource_id: value.resourceId,
      subject_key: value.subjectKey,
      tenant: value.tenant,
    };
  },
};
