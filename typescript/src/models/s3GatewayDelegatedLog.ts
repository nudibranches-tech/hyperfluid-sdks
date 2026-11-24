// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject, decodeString } from "../decode.js";
/**
 * A request the S3 gateway delegated to the platform's control backend (bucket creation and
 * configuration) instead of evaluating policy and proxying it. The platform's control backend, not
 * the gateway's policy, decides it, so there is no policy input; this records what was asked and what the control backend
 * answered. `decision_id` is the gateway's request id, the `x-s0-request-id` the control
 * backend logs.
 */
export interface S3GatewayDelegatedLog {
  /**
   * The control backend's authorisation answer. False for `denied`, for a request it never
   * answered and for an unreadable record.
   */
  allow: boolean;
  backendId: string;
  backendKind: string;
  bucket: string;
  /** The S3 error code the control backend answered, when it was an error. */
  controlError?: string | null | undefined;
  /** The HTTP status the control backend answered; absent when it never did. */
  controlStatus?: number | null | undefined;
  decisionId: string;
  /** The s3s operation, e.g. `PutBucketCors`. */
  operation: string;
  organizationId: string;
  /** `allowed` | `error` | `denied`, the gateway's own classification of the request. */
  outcome: string;
  /**
   * The gateway's note on whether it waited for a new bucket to appear in its bundle
   * (CreateBucket) or to leave it (DeleteBucket), present on those two.
   */
  placementWait?: string | null | undefined;
  reason: string;
  spanId?: string | null | undefined;
  /** The caller as the gateway authenticated it, e.g. `sa:alice`. */
  subject: string;
  tenant: string;
  traceId?: string | null | undefined;
}

/** Converts `S3GatewayDelegatedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const S3GatewayDelegatedLogSerializer = {
  parse(json: any, path = "$"): S3GatewayDelegatedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "allow",
        "backend_id",
        "backend_kind",
        "bucket",
        "control_error",
        "control_status",
        "decision_id",
        "operation",
        "organization_id",
        "outcome",
        "placement_wait",
        "reason",
        "span_id",
        "subject",
        "tenant",
        "trace_id",
      ]),
      allow: decodeBoolean(json["allow"], path, "allow"),
      backendId: decodeString(json["backend_id"], path, "backend_id"),
      backendKind: decodeString(json["backend_kind"], path, "backend_kind"),
      bucket: decodeString(json["bucket"], path, "bucket"),
      controlError:
        json["control_error"] != null
          ? decodeString(json["control_error"], path, "control_error")
          : json["control_error"],
      controlStatus:
        json["control_status"] != null
          ? decodeInteger(json["control_status"], path, "control_status")
          : json["control_status"],
      decisionId: decodeString(json["decision_id"], path, "decision_id"),
      operation: decodeString(json["operation"], path, "operation"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      outcome: decodeString(json["outcome"], path, "outcome"),
      placementWait:
        json["placement_wait"] != null
          ? decodeString(json["placement_wait"], path, "placement_wait")
          : json["placement_wait"],
      reason: decodeString(json["reason"], path, "reason"),
      spanId:
        json["span_id"] != null
          ? decodeString(json["span_id"], path, "span_id")
          : json["span_id"],
      subject: decodeString(json["subject"], path, "subject"),
      tenant: decodeString(json["tenant"], path, "tenant"),
      traceId:
        json["trace_id"] != null
          ? decodeString(json["trace_id"], path, "trace_id")
          : json["trace_id"],
    };
  },

  serialize(value: S3GatewayDelegatedLog): any {
    return {
      ...extraProperties(value, [
        "allow",
        "backendId",
        "backendKind",
        "bucket",
        "controlError",
        "controlStatus",
        "decisionId",
        "operation",
        "organizationId",
        "outcome",
        "placementWait",
        "reason",
        "spanId",
        "subject",
        "tenant",
        "traceId",
      ]),
      allow: value.allow,
      backend_id: value.backendId,
      backend_kind: value.backendKind,
      bucket: value.bucket,
      control_error: value.controlError,
      control_status: value.controlStatus,
      decision_id: value.decisionId,
      operation: value.operation,
      organization_id: value.organizationId,
      outcome: value.outcome,
      placement_wait: value.placementWait,
      reason: value.reason,
      span_id: value.spanId,
      subject: value.subject,
      tenant: value.tenant,
      trace_id: value.traceId,
    };
  },
};
