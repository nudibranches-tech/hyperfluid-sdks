// this file is @generated
import { extraProperties } from "../json.js";
import {
  type RestrictionEvaluationResult,
  RestrictionEvaluationResultSerializer,
} from "./restrictionEvaluationResult.js";
import { type SecurityDecision, SecurityDecisionSerializer } from "./securityDecision.js";
import {
  type SecurityResourceType,
  SecurityResourceTypeSerializer,
} from "./securityResourceType.js";
/**
 * A security decision log entry for the audit log system.
 *
 * This is the data payload stored in the `event` JSONB column of the `audit_logs` table.
 */
export interface SecurityDecisionLog {
  /** Client IP address. */
  clientIp?: string | null | undefined;
  /** Data dock being accessed. */
  dataDockId?: string | null | undefined;
  decision: SecurityDecision;
  /** Human-readable reason for the decision (especially for denials). */
  decisionReason?: string | null | undefined;
  /** Contextual restrictions that were evaluated. */
  evaluatedRestrictions?: RestrictionEvaluationResult[] | null | undefined;
  /** Security switches state at decision time. */
  evaluatedSwitches: { [key: string]: unknown };
  /** Operation being performed (e.g., "SelectFromColumns", "InsertIntoTable"). */
  operation: string;
  /** SHA256 hash of the query for grouping similar queries. */
  queryHash?: string | null | undefined;
  /** Correlation ID for distributed tracing. */
  requestId?: string | null | undefined;
  /** Full path to the resource (e.g., "catalog.schema.table.column"). */
  resourcePath: string;
  resourceType: SecurityResourceType;
  /** User agent string. */
  userAgent?: string | null | undefined;
  /** Snapshot of user context at decision time (attributes, clearance, etc.). */
  userContext: { [key: string]: unknown };
  /** User identifier (email or OAuth ID). */
  userId: string;
}

/** Converts `SecurityDecisionLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const SecurityDecisionLogSerializer = {
  parse(json: any): SecurityDecisionLog {
    return {
      ...extraProperties(json, [
        "client_ip",
        "data_dock_id",
        "decision",
        "decision_reason",
        "evaluated_restrictions",
        "evaluated_switches",
        "operation",
        "query_hash",
        "request_id",
        "resource_path",
        "resource_type",
        "user_agent",
        "user_context",
        "user_id",
      ]),
      clientIp: json["client_ip"],
      dataDockId: json["data_dock_id"],
      decision: SecurityDecisionSerializer.parse(json["decision"]),
      decisionReason: json["decision_reason"],
      evaluatedRestrictions:
        json["evaluated_restrictions"] != null
          ? json["evaluated_restrictions"].map((item: any) =>
              RestrictionEvaluationResultSerializer.parse(item)
            )
          : json["evaluated_restrictions"],
      evaluatedSwitches: json["evaluated_switches"],
      operation: json["operation"],
      queryHash: json["query_hash"],
      requestId: json["request_id"],
      resourcePath: json["resource_path"],
      resourceType: SecurityResourceTypeSerializer.parse(json["resource_type"]),
      userAgent: json["user_agent"],
      userContext: json["user_context"],
      userId: json["user_id"],
    };
  },

  serialize(value: SecurityDecisionLog): any {
    return {
      ...extraProperties(value, [
        "clientIp",
        "dataDockId",
        "decision",
        "decisionReason",
        "evaluatedRestrictions",
        "evaluatedSwitches",
        "operation",
        "queryHash",
        "requestId",
        "resourcePath",
        "resourceType",
        "userAgent",
        "userContext",
        "userId",
      ]),
      client_ip: value.clientIp,
      data_dock_id: value.dataDockId,
      decision: SecurityDecisionSerializer.serialize(value.decision),
      decision_reason: value.decisionReason,
      evaluated_restrictions:
        value.evaluatedRestrictions != null
          ? value.evaluatedRestrictions.map((item: any) =>
              RestrictionEvaluationResultSerializer.serialize(item)
            )
          : value.evaluatedRestrictions,
      evaluated_switches: value.evaluatedSwitches,
      operation: value.operation,
      query_hash: value.queryHash,
      request_id: value.requestId,
      resource_path: value.resourcePath,
      resource_type: SecurityResourceTypeSerializer.serialize(value.resourceType),
      user_agent: value.userAgent,
      user_context: value.userContext,
      user_id: value.userId,
    };
  },
};
