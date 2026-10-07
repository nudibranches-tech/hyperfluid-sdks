// this file is @generated
import { extraProperties } from "../json.js";

export interface SecurityDecisionLogResponse {
  clientIp?: string | null | undefined;
  dataDockId?: string | null | undefined;
  decision: string;
  decisionReason?: string | null | undefined;
  evaluatedRestrictions?: unknown | undefined;
  evaluatedSwitches: unknown;
  operation: string;
  queryHash?: string | null | undefined;
  requestId?: string | null | undefined;
  resourcePath: string;
  resourceType: string;
  userAgent?: string | null | undefined;
  userContext: unknown;
  userId: string;
}

/** Converts `SecurityDecisionLogResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const SecurityDecisionLogResponseSerializer = {
  parse(json: any): SecurityDecisionLogResponse {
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
      decision: json["decision"],
      decisionReason: json["decision_reason"],
      evaluatedRestrictions: json["evaluated_restrictions"],
      evaluatedSwitches: json["evaluated_switches"],
      operation: json["operation"],
      queryHash: json["query_hash"],
      requestId: json["request_id"],
      resourcePath: json["resource_path"],
      resourceType: json["resource_type"],
      userAgent: json["user_agent"],
      userContext: json["user_context"],
      userId: json["user_id"],
    };
  },

  serialize(value: SecurityDecisionLogResponse): any {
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
      decision: value.decision,
      decision_reason: value.decisionReason,
      evaluated_restrictions: value.evaluatedRestrictions,
      evaluated_switches: value.evaluatedSwitches,
      operation: value.operation,
      query_hash: value.queryHash,
      request_id: value.requestId,
      resource_path: value.resourcePath,
      resource_type: value.resourceType,
      user_agent: value.userAgent,
      user_context: value.userContext,
      user_id: value.userId,
    };
  },
};
