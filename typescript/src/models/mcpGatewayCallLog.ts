// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type AuditCredential, AuditCredentialSerializer } from "./auditCredential.js";
import { type AuditPhase, AuditPhaseSerializer } from "./auditPhase.js";
import { type CallOutcome, CallOutcomeSerializer } from "./callOutcome.js";
import { type McpOperation, McpOperationSerializer } from "./mcpOperation.js";
/** One record of an MCP gateway call. */
export interface McpGatewayCallLog {
  /** The user a personal key acts for (`users.id`). */
  actsForUserId?: string | null | undefined;
  /** HMAC-SHA256 of the forwarded bytes' SHA-256, under the organization's key. */
  bodyHmac?: string | null | undefined;
  bytesIn: number;
  bytesOut: number;
  callId: string;
  credential: AuditCredential;
  dataTags: string[];
  /** SHA-256 of the approved tool definition. */
  definitionHash?: string | null | undefined;
  durationMs?: number | null | undefined;
  /** The catalog entry the server comes from. */
  entry?: string | null | undefined;
  operation: McpOperation | (string & {});
  organizationId: string;
  outcome?: (CallOutcome | (string & {})) | null | undefined;
  phase: AuditPhase | (string & {});
  protocolVersion?: string | null | undefined;
  /** A short machine-readable reason when the call did not succeed. */
  reason?: string | null | undefined;
  /**
   * Derived from the organization, the call and the phase: writing the same
   * moment of the same call twice leaves one record.
   */
  recordId: string;
  /** How many identical refusals the record stands for; 1 otherwise. */
  repeated: number;
  requiredCertifications: string[];
  /** `<server>`, or `<server>/<tool>`. */
  resourceId: string;
  server: string;
  tool?: string | null | undefined;
  upstreamHost?: string | null | undefined;
  upstreamStatus?: number | null | undefined;
}

/** Converts `McpGatewayCallLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const McpGatewayCallLogSerializer = {
  parse(json: any, path = "$"): McpGatewayCallLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "acts_for_user_id",
        "body_hmac",
        "bytes_in",
        "bytes_out",
        "call_id",
        "credential",
        "data_tags",
        "definition_hash",
        "duration_ms",
        "entry",
        "operation",
        "organization_id",
        "outcome",
        "phase",
        "protocol_version",
        "reason",
        "record_id",
        "repeated",
        "required_certifications",
        "resource_id",
        "server",
        "tool",
        "upstream_host",
        "upstream_status",
      ]),
      actsForUserId:
        json["acts_for_user_id"] != null
          ? decodeString(json["acts_for_user_id"], path, "acts_for_user_id")
          : json["acts_for_user_id"],
      bodyHmac:
        json["body_hmac"] != null
          ? decodeString(json["body_hmac"], path, "body_hmac")
          : json["body_hmac"],
      bytesIn: decodeInteger(json["bytes_in"], path, "bytes_in"),
      bytesOut: decodeInteger(json["bytes_out"], path, "bytes_out"),
      callId: decodeString(json["call_id"], path, "call_id"),
      credential: AuditCredentialSerializer.parse(
        json["credential"],
        decodePath(path, "credential")
      ),
      dataTags: decodeList(
        json["data_tags"],
        path,
        "data_tags",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      definitionHash:
        json["definition_hash"] != null
          ? decodeString(json["definition_hash"], path, "definition_hash")
          : json["definition_hash"],
      durationMs:
        json["duration_ms"] != null
          ? decodeInteger(json["duration_ms"], path, "duration_ms")
          : json["duration_ms"],
      entry:
        json["entry"] != null
          ? decodeString(json["entry"], path, "entry")
          : json["entry"],
      operation: McpOperationSerializer.parse(
        json["operation"],
        decodePath(path, "operation")
      ),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      outcome:
        json["outcome"] != null
          ? CallOutcomeSerializer.parse(json["outcome"], decodePath(path, "outcome"))
          : json["outcome"],
      phase: AuditPhaseSerializer.parse(json["phase"], decodePath(path, "phase")),
      protocolVersion:
        json["protocol_version"] != null
          ? decodeString(json["protocol_version"], path, "protocol_version")
          : json["protocol_version"],
      reason:
        json["reason"] != null
          ? decodeString(json["reason"], path, "reason")
          : json["reason"],
      recordId: decodeString(json["record_id"], path, "record_id"),
      repeated: decodeInteger(json["repeated"], path, "repeated"),
      requiredCertifications: decodeList(
        json["required_certifications"],
        path,
        "required_certifications",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      resourceId: decodeString(json["resource_id"], path, "resource_id"),
      server: decodeString(json["server"], path, "server"),
      tool:
        json["tool"] != null ? decodeString(json["tool"], path, "tool") : json["tool"],
      upstreamHost:
        json["upstream_host"] != null
          ? decodeString(json["upstream_host"], path, "upstream_host")
          : json["upstream_host"],
      upstreamStatus:
        json["upstream_status"] != null
          ? decodeInteger(json["upstream_status"], path, "upstream_status")
          : json["upstream_status"],
    };
  },

  serialize(value: McpGatewayCallLog): any {
    return {
      ...extraProperties(value, [
        "actsForUserId",
        "bodyHmac",
        "bytesIn",
        "bytesOut",
        "callId",
        "credential",
        "dataTags",
        "definitionHash",
        "durationMs",
        "entry",
        "operation",
        "organizationId",
        "outcome",
        "phase",
        "protocolVersion",
        "reason",
        "recordId",
        "repeated",
        "requiredCertifications",
        "resourceId",
        "server",
        "tool",
        "upstreamHost",
        "upstreamStatus",
      ]),
      acts_for_user_id: value.actsForUserId,
      body_hmac: value.bodyHmac,
      bytes_in: value.bytesIn,
      bytes_out: value.bytesOut,
      call_id: value.callId,
      credential: AuditCredentialSerializer.serialize(value.credential),
      data_tags: value.dataTags,
      definition_hash: value.definitionHash,
      duration_ms: value.durationMs,
      entry: value.entry,
      operation: McpOperationSerializer.serialize(value.operation),
      organization_id: value.organizationId,
      outcome:
        value.outcome != null
          ? CallOutcomeSerializer.serialize(value.outcome)
          : value.outcome,
      phase: AuditPhaseSerializer.serialize(value.phase),
      protocol_version: value.protocolVersion,
      reason: value.reason,
      record_id: value.recordId,
      repeated: value.repeated,
      required_certifications: value.requiredCertifications,
      resource_id: value.resourceId,
      server: value.server,
      tool: value.tool,
      upstream_host: value.upstreamHost,
      upstream_status: value.upstreamStatus,
    };
  },
};
