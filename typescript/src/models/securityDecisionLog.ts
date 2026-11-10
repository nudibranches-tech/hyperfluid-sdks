// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeList,
  decodeMap,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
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
  decision: SecurityDecision | (string & {});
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
  resourceType: SecurityResourceType | (string & {});
  /** User agent string. */
  userAgent?: string | null | undefined;
  /** Snapshot of user context at decision time (attributes, clearance, etc.). */
  userContext: { [key: string]: unknown };
  /** User identifier (email or OAuth ID). */
  userId: string;
}

/** Converts `SecurityDecisionLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const SecurityDecisionLogSerializer = {
  parse(json: any, path = "$"): SecurityDecisionLog {
    decodeObject(json, path);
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
      clientIp:
        json["client_ip"] != null
          ? decodeString(json["client_ip"], path, "client_ip")
          : json["client_ip"],
      dataDockId:
        json["data_dock_id"] != null
          ? decodeString(json["data_dock_id"], path, "data_dock_id")
          : json["data_dock_id"],
      decision: SecurityDecisionSerializer.parse(
        json["decision"],
        decodePath(path, "decision")
      ),
      decisionReason:
        json["decision_reason"] != null
          ? decodeString(json["decision_reason"], path, "decision_reason")
          : json["decision_reason"],
      evaluatedRestrictions:
        json["evaluated_restrictions"] != null
          ? decodeList(
              json["evaluated_restrictions"],
              path,
              "evaluated_restrictions",
              (item: any, p: string, i: number) =>
                RestrictionEvaluationResultSerializer.parse(item, decodePath(p, i))
            )
          : json["evaluated_restrictions"],
      evaluatedSwitches: decodeMap(
        json["evaluated_switches"],
        path,
        "evaluated_switches",
        (entry: any) => entry
      ),
      operation: decodeString(json["operation"], path, "operation"),
      queryHash:
        json["query_hash"] != null
          ? decodeString(json["query_hash"], path, "query_hash")
          : json["query_hash"],
      requestId:
        json["request_id"] != null
          ? decodeString(json["request_id"], path, "request_id")
          : json["request_id"],
      resourcePath: decodeString(json["resource_path"], path, "resource_path"),
      resourceType: SecurityResourceTypeSerializer.parse(
        json["resource_type"],
        decodePath(path, "resource_type")
      ),
      userAgent:
        json["user_agent"] != null
          ? decodeString(json["user_agent"], path, "user_agent")
          : json["user_agent"],
      userContext: decodeMap(
        json["user_context"],
        path,
        "user_context",
        (entry: any) => entry
      ),
      userId: decodeString(json["user_id"], path, "user_id"),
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
