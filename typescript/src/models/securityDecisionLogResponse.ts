// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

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
  parse(json: any, path = "$"): SecurityDecisionLogResponse {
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
      decision: decodeString(json["decision"], path, "decision"),
      decisionReason:
        json["decision_reason"] != null
          ? decodeString(json["decision_reason"], path, "decision_reason")
          : json["decision_reason"],
      evaluatedRestrictions: json["evaluated_restrictions"],
      evaluatedSwitches: json["evaluated_switches"],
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
      resourceType: decodeString(json["resource_type"], path, "resource_type"),
      userAgent:
        json["user_agent"] != null
          ? decodeString(json["user_agent"], path, "user_agent")
          : json["user_agent"],
      userContext: json["user_context"],
      userId: decodeString(json["user_id"], path, "user_id"),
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
