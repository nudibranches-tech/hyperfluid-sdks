// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): S3GatewayGateDeniedLog {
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
      accessKeyId: json["access_key_id"],
      decisionId: json["decision_id"],
      operation: json["operation"],
      organizationId: json["organization_id"],
      reason: json["reason"],
      spanId: json["span_id"],
      stage: json["stage"],
      suppressedSinceLast: json["suppressed_since_last"],
      tenant: json["tenant"],
      traceId: json["trace_id"],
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
