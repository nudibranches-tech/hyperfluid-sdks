// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeList,
  decodeMap,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type S3VersionedKey, S3VersionedKeySerializer } from "./s3VersionedKey.js";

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
  /** The subset of `versions` a multi-delete's policy refused. */
  deniedVersions?: S3VersionedKey[] | undefined;
  /** `gateway.session.login`: the login of the SFTP session the decision belongs to. */
  login?: string | null | undefined;
  object?: string | null | undefined;
  obligations: { [key: string]: unknown };
  organizationId: string;
  outcome: string;
  prefix?: string | null | undefined;
  /**
   * `input.request.protocol`: `sftp` for a decision of the SFTP front; on an S3
   * record `s3`, or absent from a gateway that predates the SFTP front.
   */
  protocol?: string | null | undefined;
  reason: string;
  /**
   * The Object Lock state the request asked for (`mode`, `retain_until`,
   * `retain_days`, `legal_hold`), as s0 put it in the input: present on a
   * retention or legal-hold request and on a write carrying the inline
   * lock headers, so the record names the hold or the period.
   */
  requestedRetention?: { [key: string]: unknown } | null | undefined;
  /** `gateway.session.session_id`: joins the decision to its [`SftpSessionEventLog`] rows. */
  sessionId?: string | null | undefined;
  /** `gateway.session.sftp_op`: the SFTP request (`OPEN`, `RENAME`…). */
  sftpOp?: string | null | undefined;
  spanId?: string | null | undefined;
  subject: string;
  tenant: string;
  traceId?: string | null | undefined;
  /** The (key, version) pairs a versioned delete named. */
  versions?: S3VersionedKey[] | undefined;
}

/** Converts `S3GatewayDecisionLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const S3GatewayDecisionLogSerializer = {
  parse(json: any, path = "$"): S3GatewayDecisionLog {
    decodeObject(json, path);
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
        "denied_versions",
        "login",
        "object",
        "obligations",
        "organization_id",
        "outcome",
        "prefix",
        "protocol",
        "reason",
        "requested_retention",
        "session_id",
        "sftp_op",
        "span_id",
        "subject",
        "tenant",
        "trace_id",
        "versions",
      ]),
      action: decodeString(json["action"], path, "action"),
      allow: decodeBoolean(json["allow"], path, "allow"),
      backendId: decodeString(json["backend_id"], path, "backend_id"),
      backendKind: decodeString(json["backend_kind"], path, "backend_kind"),
      backendStatus:
        json["backend_status"] != null
          ? decodeInteger(json["backend_status"], path, "backend_status")
          : json["backend_status"],
      bucket: decodeString(json["bucket"], path, "bucket"),
      copySource:
        json["copy_source"] != null
          ? decodeMap(json["copy_source"], path, "copy_source", (entry: any) => entry)
          : json["copy_source"],
      decisionId: decodeString(json["decision_id"], path, "decision_id"),
      deleteKeys:
        json["delete_keys"] != null
          ? decodeList(
              json["delete_keys"],
              path,
              "delete_keys",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : json["delete_keys"],
      deniedKeys: decodeList(
        json["denied_keys"],
        path,
        "denied_keys",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      deniedVersions:
        json["denied_versions"] != null
          ? decodeList(
              json["denied_versions"],
              path,
              "denied_versions",
              (item: any, p: string, i: number) =>
                S3VersionedKeySerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      login:
        json["login"] != null
          ? decodeString(json["login"], path, "login")
          : json["login"],
      object:
        json["object"] != null
          ? decodeString(json["object"], path, "object")
          : json["object"],
      obligations: decodeMap(
        json["obligations"],
        path,
        "obligations",
        (entry: any) => entry
      ),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      outcome: decodeString(json["outcome"], path, "outcome"),
      prefix:
        json["prefix"] != null
          ? decodeString(json["prefix"], path, "prefix")
          : json["prefix"],
      protocol:
        json["protocol"] != null
          ? decodeString(json["protocol"], path, "protocol")
          : json["protocol"],
      reason: decodeString(json["reason"], path, "reason"),
      requestedRetention:
        json["requested_retention"] != null
          ? decodeMap(
              json["requested_retention"],
              path,
              "requested_retention",
              (entry: any) => entry
            )
          : json["requested_retention"],
      sessionId:
        json["session_id"] != null
          ? decodeString(json["session_id"], path, "session_id")
          : json["session_id"],
      sftpOp:
        json["sftp_op"] != null
          ? decodeString(json["sftp_op"], path, "sftp_op")
          : json["sftp_op"],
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
      versions:
        json["versions"] != null
          ? decodeList(
              json["versions"],
              path,
              "versions",
              (item: any, p: string, i: number) =>
                S3VersionedKeySerializer.parse(item, decodePath(p, i))
            )
          : undefined,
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
        "deniedVersions",
        "login",
        "object",
        "obligations",
        "organizationId",
        "outcome",
        "prefix",
        "protocol",
        "reason",
        "requestedRetention",
        "sessionId",
        "sftpOp",
        "spanId",
        "subject",
        "tenant",
        "traceId",
        "versions",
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
      denied_versions:
        value.deniedVersions != null
          ? value.deniedVersions.map((item: any) =>
              S3VersionedKeySerializer.serialize(item)
            )
          : undefined,
      login: value.login,
      object: value.object,
      obligations: value.obligations,
      organization_id: value.organizationId,
      outcome: value.outcome,
      prefix: value.prefix,
      protocol: value.protocol,
      reason: value.reason,
      requested_retention: value.requestedRetention,
      session_id: value.sessionId,
      sftp_op: value.sftpOp,
      span_id: value.spanId,
      subject: value.subject,
      tenant: value.tenant,
      trace_id: value.traceId,
      versions:
        value.versions != null
          ? value.versions.map((item: any) => S3VersionedKeySerializer.serialize(item))
          : undefined,
    };
  },
};
