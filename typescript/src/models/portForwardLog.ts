// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type PortForwardEndReason,
  PortForwardEndReasonSerializer,
} from "./portForwardEndReason.js";
import { type PortForwardPhase, PortForwardPhaseSerializer } from "./portForwardPhase.js";
import {
  type PortForwardPrincipalKind,
  PortForwardPrincipalKindSerializer,
} from "./portForwardPrincipalKind.js";
/**
 * Audit payload for one row of a port-forward session (ADR-0062). The actor
 * is the enclosing request's `oauth_id` (the caller's Keycloak subject).
 *
 * The bytes relayed are never captured, only counted. `invocation_id` and
 * `user_agent` come from the client and are untrusted: grouping and display
 * only.
 */
export interface PortForwardLog {
  bytesFromGuest?: number | null | undefined;
  bytesToGuest?: number | null | undefined;
  /** The service account's Keycloak client id, for a service account. */
  clientId?: string | null | undefined;
  containerPort: number;
  /** `active` (so far) and `closed`. */
  durationSeconds?: number | null | undefined;
  endReason?: (PortForwardEndReason | (string & {})) | null | undefined;
  harborSlug: string;
  /** The `hfctl` invocation that opened the session (client header). */
  invocationId?: string | null | undefined;
  phase: PortForwardPhase | (string & {});
  portName: string;
  principalKind: PortForwardPrincipalKind | (string & {});
  /** One id per relay process. */
  relayBootId: string;
  /** The relay pod's name. */
  relayReplica: string;
  /**
   * `<harbor_slug>/<target_id>`, the target's HRN path, named
   * `resource_id` so the audit-log API's existing
   * `event->'data'->>'resource_id'` filter reaches this event.
   */
  resourceId: string;
  /** The service account's console id, for a service account. */
  serviceAccountId?: string | null | undefined;
  /** The server-side session id (UUID v7). */
  sessionId: string;
  targetId: string;
  /** `virtual_machine` in tranche T1. */
  targetKind: string;
  tokenRefreshes?: number | null | undefined;
  /** `opened` only. */
  userAgent?: string | null | undefined;
}

/** Converts `PortForwardLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const PortForwardLogSerializer = {
  parse(json: any, path = "$"): PortForwardLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "bytes_from_guest",
        "bytes_to_guest",
        "client_id",
        "container_port",
        "duration_seconds",
        "end_reason",
        "harbor_slug",
        "invocation_id",
        "phase",
        "port_name",
        "principal_kind",
        "relay_boot_id",
        "relay_replica",
        "resource_id",
        "service_account_id",
        "session_id",
        "target_id",
        "target_kind",
        "token_refreshes",
        "user_agent",
      ]),
      bytesFromGuest:
        json["bytes_from_guest"] != null
          ? decodeInteger(json["bytes_from_guest"], path, "bytes_from_guest")
          : json["bytes_from_guest"],
      bytesToGuest:
        json["bytes_to_guest"] != null
          ? decodeInteger(json["bytes_to_guest"], path, "bytes_to_guest")
          : json["bytes_to_guest"],
      clientId:
        json["client_id"] != null
          ? decodeString(json["client_id"], path, "client_id")
          : json["client_id"],
      containerPort: decodeInteger(json["container_port"], path, "container_port"),
      durationSeconds:
        json["duration_seconds"] != null
          ? decodeInteger(json["duration_seconds"], path, "duration_seconds")
          : json["duration_seconds"],
      endReason:
        json["end_reason"] != null
          ? PortForwardEndReasonSerializer.parse(
              json["end_reason"],
              decodePath(path, "end_reason")
            )
          : json["end_reason"],
      harborSlug: decodeString(json["harbor_slug"], path, "harbor_slug"),
      invocationId:
        json["invocation_id"] != null
          ? decodeString(json["invocation_id"], path, "invocation_id")
          : json["invocation_id"],
      phase: PortForwardPhaseSerializer.parse(json["phase"], decodePath(path, "phase")),
      portName: decodeString(json["port_name"], path, "port_name"),
      principalKind: PortForwardPrincipalKindSerializer.parse(
        json["principal_kind"],
        decodePath(path, "principal_kind")
      ),
      relayBootId: decodeString(json["relay_boot_id"], path, "relay_boot_id"),
      relayReplica: decodeString(json["relay_replica"], path, "relay_replica"),
      resourceId: decodeString(json["resource_id"], path, "resource_id"),
      serviceAccountId:
        json["service_account_id"] != null
          ? decodeString(json["service_account_id"], path, "service_account_id")
          : json["service_account_id"],
      sessionId: decodeString(json["session_id"], path, "session_id"),
      targetId: decodeString(json["target_id"], path, "target_id"),
      targetKind: decodeString(json["target_kind"], path, "target_kind"),
      tokenRefreshes:
        json["token_refreshes"] != null
          ? decodeInteger(json["token_refreshes"], path, "token_refreshes")
          : json["token_refreshes"],
      userAgent:
        json["user_agent"] != null
          ? decodeString(json["user_agent"], path, "user_agent")
          : json["user_agent"],
    };
  },

  serialize(value: PortForwardLog): any {
    return {
      ...extraProperties(value, [
        "bytesFromGuest",
        "bytesToGuest",
        "clientId",
        "containerPort",
        "durationSeconds",
        "endReason",
        "harborSlug",
        "invocationId",
        "phase",
        "portName",
        "principalKind",
        "relayBootId",
        "relayReplica",
        "resourceId",
        "serviceAccountId",
        "sessionId",
        "targetId",
        "targetKind",
        "tokenRefreshes",
        "userAgent",
      ]),
      bytes_from_guest: value.bytesFromGuest,
      bytes_to_guest: value.bytesToGuest,
      client_id: value.clientId,
      container_port: value.containerPort,
      duration_seconds: value.durationSeconds,
      end_reason:
        value.endReason != null
          ? PortForwardEndReasonSerializer.serialize(value.endReason)
          : value.endReason,
      harbor_slug: value.harborSlug,
      invocation_id: value.invocationId,
      phase: PortForwardPhaseSerializer.serialize(value.phase),
      port_name: value.portName,
      principal_kind: PortForwardPrincipalKindSerializer.serialize(value.principalKind),
      relay_boot_id: value.relayBootId,
      relay_replica: value.relayReplica,
      resource_id: value.resourceId,
      service_account_id: value.serviceAccountId,
      session_id: value.sessionId,
      target_id: value.targetId,
      target_kind: value.targetKind,
      token_refreshes: value.tokenRefreshes,
      user_agent: value.userAgent,
    };
  },
};
