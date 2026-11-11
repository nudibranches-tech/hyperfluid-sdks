// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject, decodeString } from "../decode.js";
/**
 * Allowed reads or lists of one platform service account, one session and one
 * operation on one bucket, that the S3 gateway folded into one record
 * (s0 ADR-011, hyperfluid ADR-0047 D6). It names the volume, not the objects.
 */
export interface S3GatewayAccessSummaryLog {
  /** The access-key id the requests were signed with (never the secret). */
  accessKeyId?: string | null | undefined;
  /** `read_objects` | `list_objects` | `read`. */
  action: string;
  backendId: string;
  bucket: string;
  /** The first folded request's decision id. */
  decisionId: string;
  /** RFC 3339: the earliest and latest decision times folded in. */
  firstAt: string;
  lastAt: string;
  method: string;
  /** The control plane's name for the bucket, when the bundle placed it. */
  objectName?: string | null | undefined;
  /** The s3s operation, e.g. `GetObject`. */
  operation: string;
  organizationId: string;
  presigned: boolean;
  requests: number;
  spanId?: string | null | undefined;
  /** The service account's client id. */
  subject: string;
  tenant: string;
  traceId?: string | null | undefined;
}

/** Converts `S3GatewayAccessSummaryLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const S3GatewayAccessSummaryLogSerializer = {
  parse(json: any, path = "$"): S3GatewayAccessSummaryLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "access_key_id",
        "action",
        "backend_id",
        "bucket",
        "decision_id",
        "first_at",
        "last_at",
        "method",
        "object_name",
        "operation",
        "organization_id",
        "presigned",
        "requests",
        "span_id",
        "subject",
        "tenant",
        "trace_id",
      ]),
      accessKeyId:
        json["access_key_id"] != null
          ? decodeString(json["access_key_id"], path, "access_key_id")
          : json["access_key_id"],
      action: decodeString(json["action"], path, "action"),
      backendId: decodeString(json["backend_id"], path, "backend_id"),
      bucket: decodeString(json["bucket"], path, "bucket"),
      decisionId: decodeString(json["decision_id"], path, "decision_id"),
      firstAt: decodeString(json["first_at"], path, "first_at"),
      lastAt: decodeString(json["last_at"], path, "last_at"),
      method: decodeString(json["method"], path, "method"),
      objectName:
        json["object_name"] != null
          ? decodeString(json["object_name"], path, "object_name")
          : json["object_name"],
      operation: decodeString(json["operation"], path, "operation"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      presigned: decodeBoolean(json["presigned"], path, "presigned"),
      requests: decodeInteger(json["requests"], path, "requests"),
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

  serialize(value: S3GatewayAccessSummaryLog): any {
    return {
      ...extraProperties(value, [
        "accessKeyId",
        "action",
        "backendId",
        "bucket",
        "decisionId",
        "firstAt",
        "lastAt",
        "method",
        "objectName",
        "operation",
        "organizationId",
        "presigned",
        "requests",
        "spanId",
        "subject",
        "tenant",
        "traceId",
      ]),
      access_key_id: value.accessKeyId,
      action: value.action,
      backend_id: value.backendId,
      bucket: value.bucket,
      decision_id: value.decisionId,
      first_at: value.firstAt,
      last_at: value.lastAt,
      method: value.method,
      object_name: value.objectName,
      operation: value.operation,
      organization_id: value.organizationId,
      presigned: value.presigned,
      requests: value.requests,
      span_id: value.spanId,
      subject: value.subject,
      tenant: value.tenant,
      trace_id: value.traceId,
    };
  },
};
