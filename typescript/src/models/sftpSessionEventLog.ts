// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type SftpSessionEventKind,
  SftpSessionEventKindSerializer,
} from "./sftpSessionEventKind.js";
/**
 * A connection-level event of the SFTP front: a login, a failed login, a ban, a
 * pre-auth refusal or a disconnect (s0 ADR-014 D13, `path = sftp/session`).
 *
 * `organization_id` is the organization whose **endpoint** received the
 * connection, read from the gateway-set label, never from `login` or `tenant`
 * (both are client claims on a failed login). `suppressed_since_last` is a
 * count of budgeted events s0 did not record: it is stored as is, never
 * multiplied into events.
 */
export interface SftpSessionEventLog {
  allow: boolean;
  /** `publickey` | `openssh-cert`. */
  authMethod?: string | null | undefined;
  bytesIn?: number | null | undefined;
  bytesOut?: number | null | undefined;
  certKeyId?: string | null | undefined;
  clientIp: string;
  /**
   * `true` when the gateway cannot see the partner's address (it is the
   * node's or a load balancer's): do not read `client_ip` as the partner's.
   */
  clientIpUntrusted: boolean;
  /** `auth_failed` only: the credential did not match (counts toward a ban). */
  credentialMismatch?: boolean | null | undefined;
  decisionId: string;
  /** `disconnected` only. */
  durationSecs?: number | null | undefined;
  event: SftpSessionEventKind | (string & {});
  keyFingerprint?: string | null | undefined;
  keyType?: string | null | undefined;
  /**
   * The login the client claimed; unverified unless the event is
   * `auth_succeeded` or `disconnected`.
   */
  login?: string | null | undefined;
  operations?: number | null | undefined;
  organizationId: string;
  reason: string;
  sessionId: string;
  spanId?: string | null | undefined;
  /**
   * Budgeted events the gateway did not record since the last one it did;
   * non-zero means the stream is sampled.
   */
  suppressedSinceLast: number;
  tenant?: string | null | undefined;
  traceId?: string | null | undefined;
}

/** Converts `SftpSessionEventLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const SftpSessionEventLogSerializer = {
  parse(json: any, path = "$"): SftpSessionEventLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "allow",
        "auth_method",
        "bytes_in",
        "bytes_out",
        "cert_key_id",
        "client_ip",
        "client_ip_untrusted",
        "credential_mismatch",
        "decision_id",
        "duration_secs",
        "event",
        "key_fingerprint",
        "key_type",
        "login",
        "operations",
        "organization_id",
        "reason",
        "session_id",
        "span_id",
        "suppressed_since_last",
        "tenant",
        "trace_id",
      ]),
      allow: decodeBoolean(json["allow"], path, "allow"),
      authMethod:
        json["auth_method"] != null
          ? decodeString(json["auth_method"], path, "auth_method")
          : json["auth_method"],
      bytesIn:
        json["bytes_in"] != null
          ? decodeInteger(json["bytes_in"], path, "bytes_in")
          : json["bytes_in"],
      bytesOut:
        json["bytes_out"] != null
          ? decodeInteger(json["bytes_out"], path, "bytes_out")
          : json["bytes_out"],
      certKeyId:
        json["cert_key_id"] != null
          ? decodeString(json["cert_key_id"], path, "cert_key_id")
          : json["cert_key_id"],
      clientIp: decodeString(json["client_ip"], path, "client_ip"),
      clientIpUntrusted: decodeBoolean(
        json["client_ip_untrusted"],
        path,
        "client_ip_untrusted"
      ),
      credentialMismatch:
        json["credential_mismatch"] != null
          ? decodeBoolean(json["credential_mismatch"], path, "credential_mismatch")
          : json["credential_mismatch"],
      decisionId: decodeString(json["decision_id"], path, "decision_id"),
      durationSecs:
        json["duration_secs"] != null
          ? decodeInteger(json["duration_secs"], path, "duration_secs")
          : json["duration_secs"],
      event: SftpSessionEventKindSerializer.parse(
        json["event"],
        decodePath(path, "event")
      ),
      keyFingerprint:
        json["key_fingerprint"] != null
          ? decodeString(json["key_fingerprint"], path, "key_fingerprint")
          : json["key_fingerprint"],
      keyType:
        json["key_type"] != null
          ? decodeString(json["key_type"], path, "key_type")
          : json["key_type"],
      login:
        json["login"] != null
          ? decodeString(json["login"], path, "login")
          : json["login"],
      operations:
        json["operations"] != null
          ? decodeInteger(json["operations"], path, "operations")
          : json["operations"],
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      reason: decodeString(json["reason"], path, "reason"),
      sessionId: decodeString(json["session_id"], path, "session_id"),
      spanId:
        json["span_id"] != null
          ? decodeString(json["span_id"], path, "span_id")
          : json["span_id"],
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

  serialize(value: SftpSessionEventLog): any {
    return {
      ...extraProperties(value, [
        "allow",
        "authMethod",
        "bytesIn",
        "bytesOut",
        "certKeyId",
        "clientIp",
        "clientIpUntrusted",
        "credentialMismatch",
        "decisionId",
        "durationSecs",
        "event",
        "keyFingerprint",
        "keyType",
        "login",
        "operations",
        "organizationId",
        "reason",
        "sessionId",
        "spanId",
        "suppressedSinceLast",
        "tenant",
        "traceId",
      ]),
      allow: value.allow,
      auth_method: value.authMethod,
      bytes_in: value.bytesIn,
      bytes_out: value.bytesOut,
      cert_key_id: value.certKeyId,
      client_ip: value.clientIp,
      client_ip_untrusted: value.clientIpUntrusted,
      credential_mismatch: value.credentialMismatch,
      decision_id: value.decisionId,
      duration_secs: value.durationSecs,
      event: SftpSessionEventKindSerializer.serialize(value.event),
      key_fingerprint: value.keyFingerprint,
      key_type: value.keyType,
      login: value.login,
      operations: value.operations,
      organization_id: value.organizationId,
      reason: value.reason,
      session_id: value.sessionId,
      span_id: value.spanId,
      suppressed_since_last: value.suppressedSinceLast,
      tenant: value.tenant,
      trace_id: value.traceId,
    };
  },
};
