// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";
/**
 * Structured projection of a **control-plane** (console) authorization decision,
 * distilled from the raw OPA decision log for `console/authz/decision`. This is
 * the `event` payload stored for the `console_authz_decision` audit-log type and
 * rendered by the audit-log UI.
 *
 * `organization_id` is the trusted scoping key (set by the PEP from the
 * authenticated request, never the client). Per-org isolation on read relies on
 * it: the read path filters `WHERE organization_id = $1` after an `is_viewer`
 * check, so a correctly-attributed org here is what prevents cross-org leakage.
 */
export interface ConsoleAuthzDecisionLog {
  /** The requested action key, e.g. `secret:create`. */
  action: string;
  /** The decision outcome — `true` = allowed, `false` = denied. */
  allow: boolean;
  clientId?: string | null | undefined;
  decisionId: string;
  organizationId: string;
  /** "user" | "service_account" | "unknown". */
  principalKind: string;
  /** Canonical resource name the request targeted, `hrn:<org>:<type>:<id>`. */
  resourceHrn: string;
  /** The `<id>` segment of the HRN (empty for collection/type-level requests). */
  resourceId?: string | null | undefined;
  /** The `<resource_type>` half of the action key, e.g. `secret`. */
  resourceType?: string | null | undefined;
  spanId?: string | null | undefined;
  /**
   * The principal's OPA subject (a user's OIDC `sub`, or a service account's
   * `client_id`).
   */
  subject: string;
  traceId?: string | null | undefined;
}

/** Converts `ConsoleAuthzDecisionLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const ConsoleAuthzDecisionLogSerializer = {
  parse(json: any, path = "$"): ConsoleAuthzDecisionLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "action",
        "allow",
        "client_id",
        "decision_id",
        "organization_id",
        "principal_kind",
        "resource_hrn",
        "resource_id",
        "resource_type",
        "span_id",
        "subject",
        "trace_id",
      ]),
      action: decodeString(json["action"], path, "action"),
      allow: decodeBoolean(json["allow"], path, "allow"),
      clientId:
        json["client_id"] != null
          ? decodeString(json["client_id"], path, "client_id")
          : json["client_id"],
      decisionId: decodeString(json["decision_id"], path, "decision_id"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      principalKind: decodeString(json["principal_kind"], path, "principal_kind"),
      resourceHrn: decodeString(json["resource_hrn"], path, "resource_hrn"),
      resourceId:
        json["resource_id"] != null
          ? decodeString(json["resource_id"], path, "resource_id")
          : json["resource_id"],
      resourceType:
        json["resource_type"] != null
          ? decodeString(json["resource_type"], path, "resource_type")
          : json["resource_type"],
      spanId:
        json["span_id"] != null
          ? decodeString(json["span_id"], path, "span_id")
          : json["span_id"],
      subject: decodeString(json["subject"], path, "subject"),
      traceId:
        json["trace_id"] != null
          ? decodeString(json["trace_id"], path, "trace_id")
          : json["trace_id"],
    };
  },

  serialize(value: ConsoleAuthzDecisionLog): any {
    return {
      ...extraProperties(value, [
        "action",
        "allow",
        "clientId",
        "decisionId",
        "organizationId",
        "principalKind",
        "resourceHrn",
        "resourceId",
        "resourceType",
        "spanId",
        "subject",
        "traceId",
      ]),
      action: value.action,
      allow: value.allow,
      client_id: value.clientId,
      decision_id: value.decisionId,
      organization_id: value.organizationId,
      principal_kind: value.principalKind,
      resource_hrn: value.resourceHrn,
      resource_id: value.resourceId,
      resource_type: value.resourceType,
      span_id: value.spanId,
      subject: value.subject,
      trace_id: value.traceId,
    };
  },
};
