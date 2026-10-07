// this file is @generated
import { extraProperties } from "../json.js";

export interface OpaDecisionLog {
  bundles?: { [key: string]: unknown } | undefined;
  decisionId: string;
  erased?: string[] | null | undefined;
  gate?: { [key: string]: unknown } | null | undefined;
  gateway?: { [key: string]: unknown } | null | undefined;
  input?: { [key: string]: unknown } | undefined;
  labels: { [key: string]: unknown };
  masked?: string[] | null | undefined;
  metrics?: { [key: string]: unknown } | null | undefined;
  ndBuiltinCache?: boolean | null | undefined;
  path: string;
  query?: string | null | undefined;
  reqId?: number | null | undefined;
  requestContext?: { [key: string]: unknown } | null | undefined;
  requestedBy: string;
  result?: { [key: string]: unknown } | null | undefined;
  spanId?: string | null | undefined;
  timestamp: string;
  traceId?: string | null | undefined;
}

/** Converts `OpaDecisionLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const OpaDecisionLogSerializer = {
  parse(json: any): OpaDecisionLog {
    return {
      ...extraProperties(json, [
        "bundles",
        "decision_id",
        "erased",
        "gate",
        "gateway",
        "input",
        "labels",
        "masked",
        "metrics",
        "nd_builtin_cache",
        "path",
        "query",
        "req_id",
        "request_context",
        "requested_by",
        "result",
        "span_id",
        "timestamp",
        "trace_id",
      ]),
      bundles: json["bundles"],
      decisionId: json["decision_id"],
      erased: json["erased"],
      gate: json["gate"],
      gateway: json["gateway"],
      input: json["input"],
      labels: json["labels"],
      masked: json["masked"],
      metrics: json["metrics"],
      ndBuiltinCache: json["nd_builtin_cache"],
      path: json["path"],
      query: json["query"],
      reqId: json["req_id"],
      requestContext: json["request_context"],
      requestedBy: json["requested_by"],
      result: json["result"],
      spanId: json["span_id"],
      timestamp: json["timestamp"],
      traceId: json["trace_id"],
    };
  },

  serialize(value: OpaDecisionLog): any {
    return {
      ...extraProperties(value, [
        "bundles",
        "decisionId",
        "erased",
        "gate",
        "gateway",
        "input",
        "labels",
        "masked",
        "metrics",
        "ndBuiltinCache",
        "path",
        "query",
        "reqId",
        "requestContext",
        "requestedBy",
        "result",
        "spanId",
        "timestamp",
        "traceId",
      ]),
      bundles: value.bundles,
      decision_id: value.decisionId,
      erased: value.erased,
      gate: value.gate,
      gateway: value.gateway,
      input: value.input,
      labels: value.labels,
      masked: value.masked,
      metrics: value.metrics,
      nd_builtin_cache: value.ndBuiltinCache,
      path: value.path,
      query: value.query,
      req_id: value.reqId,
      request_context: value.requestContext,
      requested_by: value.requestedBy,
      result: value.result,
      span_id: value.spanId,
      timestamp: value.timestamp,
      trace_id: value.traceId,
    };
  },
};
