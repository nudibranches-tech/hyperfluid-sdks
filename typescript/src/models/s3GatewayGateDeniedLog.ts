// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/**
 * A request the S3 gateway refused at its pre-policy gate. There is no
 * principal to attribute it to (an unsigned request, a forged or expired
 * credential); the org is the gateway's own, stamped by the operator, so the
 * event reads as "an access attempt against this org's gateway".
 */
export interface S3GatewayGateDeniedLog {
  /** The access-key id presented, when one was (never the secret). */
  accessKeyId?: string | null | undefined;
  decisionId: string;
  /** The s3s operation the request resolved to, e.g. `ListObjectsV2`. */
  operation: string;
  organizationId: string;
  reason: string;
  spanId?: string | null | undefined;
  /** `anonymous` | `operation_not_enforced` | `identity_rejected` | `tenant_not_routable`. */
  stage: string;
  /**
   * Gate denials the gateway rate-limited away since the last one it
   * recorded; non-zero means the stream is sampled.
   */
  suppressedSinceLast: number;
  tenant?: string | null | undefined;
  traceId?: string | null | undefined;
}

/** Converts `S3GatewayGateDeniedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const S3GatewayGateDeniedLogSerializer = {
  parse(json: any, path = "$"): S3GatewayGateDeniedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "access_key_id",
        "decision_id",
        "operation",
        "organization_id",
        "reason",
        "span_id",
        "stage",
        "suppressed_since_last",
        "tenant",
        "trace_id",
      ]),
      accessKeyId:
        json["access_key_id"] != null
          ? decodeString(json["access_key_id"], path, "access_key_id")
          : json["access_key_id"],
      decisionId: decodeString(json["decision_id"], path, "decision_id"),
      operation: decodeString(json["operation"], path, "operation"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      reason: decodeString(json["reason"], path, "reason"),
      spanId:
        json["span_id"] != null
          ? decodeString(json["span_id"], path, "span_id")
          : json["span_id"],
      stage: decodeString(json["stage"], path, "stage"),
      suppressedSinceLast: decodeInteger(
        json["suppressed_since_last"],
        path,
        "suppressed_since_last"
      ),
      tenant:
        json["tenant"] != null
          ? decodeString(json["tenant"], path, "tenant")
          : json["tenant"],
      traceId:
        json["trace_id"] != null
          ? decodeString(json["trace_id"], path, "trace_id")
          : json["trace_id"],
    };
  },

  serialize(value: S3GatewayGateDeniedLog): any {
    return {
      ...extraProperties(value, [
        "accessKeyId",
        "decisionId",
        "operation",
        "organizationId",
        "reason",
        "spanId",
        "stage",
        "suppressedSinceLast",
        "tenant",
        "traceId",
      ]),
      access_key_id: value.accessKeyId,
      decision_id: value.decisionId,
      operation: value.operation,
      organization_id: value.organizationId,
      reason: value.reason,
      span_id: value.spanId,
      stage: value.stage,
      suppressed_since_last: value.suppressedSinceLast,
      tenant: value.tenant,
      trace_id: value.traceId,
    };
  },
};
