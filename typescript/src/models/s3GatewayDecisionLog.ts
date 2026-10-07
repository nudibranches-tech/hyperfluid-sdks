// this file is @generated
import { extraProperties } from "../json.js";

export interface S3GatewayDecisionLog {
  action: string;
  allow: boolean;
  backendId: string;
  backendKind: string;
  backendStatus?: number | null | undefined;
  bucket: string;
  copySource?: { [key: string]: unknown } | null | undefined;
  decisionId: string;
  deleteKeys?: string[] | null | undefined;
  deniedKeys: string[];
  object?: string | null | undefined;
  obligations: { [key: string]: unknown };
  organizationId: string;
  outcome: string;
  prefix?: string | null | undefined;
  reason: string;
  spanId?: string | null | undefined;
  subject: string;
  tenant: string;
  traceId?: string | null | undefined;
}

/** Converts `S3GatewayDecisionLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const S3GatewayDecisionLogSerializer = {
  parse(json: any): S3GatewayDecisionLog {
    return {
      ...extraProperties(json, [
        "action",
        "allow",
        "backend_id",
        "backend_kind",
        "backend_status",
        "bucket",
        "copy_source",
        "decision_id",
        "delete_keys",
        "denied_keys",
        "object",
        "obligations",
        "organization_id",
        "outcome",
        "prefix",
        "reason",
        "span_id",
        "subject",
        "tenant",
        "trace_id",
      ]),
      action: json["action"],
      allow: json["allow"],
      backendId: json["backend_id"],
      backendKind: json["backend_kind"],
      backendStatus: json["backend_status"],
      bucket: json["bucket"],
      copySource: json["copy_source"],
      decisionId: json["decision_id"],
      deleteKeys: json["delete_keys"],
      deniedKeys: json["denied_keys"],
      object: json["object"],
      obligations: json["obligations"],
      organizationId: json["organization_id"],
      outcome: json["outcome"],
      prefix: json["prefix"],
      reason: json["reason"],
      spanId: json["span_id"],
      subject: json["subject"],
      tenant: json["tenant"],
      traceId: json["trace_id"],
    };
  },

  serialize(value: S3GatewayDecisionLog): any {
    return {
      ...extraProperties(value, [
        "action",
        "allow",
        "backendId",
        "backendKind",
        "backendStatus",
        "bucket",
        "copySource",
        "decisionId",
        "deleteKeys",
        "deniedKeys",
        "object",
        "obligations",
        "organizationId",
        "outcome",
        "prefix",
        "reason",
        "spanId",
        "subject",
        "tenant",
        "traceId",
      ]),
      action: value.action,
      allow: value.allow,
      backend_id: value.backendId,
      backend_kind: value.backendKind,
      backend_status: value.backendStatus,
      bucket: value.bucket,
      copy_source: value.copySource,
      decision_id: value.decisionId,
      delete_keys: value.deleteKeys,
      denied_keys: value.deniedKeys,
      object: value.object,
      obligations: value.obligations,
      organization_id: value.organizationId,
      outcome: value.outcome,
      prefix: value.prefix,
      reason: value.reason,
      span_id: value.spanId,
      subject: value.subject,
      tenant: value.tenant,
      trace_id: value.traceId,
    };
  },
};
