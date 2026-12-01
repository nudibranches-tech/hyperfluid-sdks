// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeList,
  decodeMap,
  decodeObject,
  decodeString,
} from "../decode.js";

export interface OpaDecisionLog {
  bundles?: { [key: string]: unknown } | undefined;
  decisionId: string;
  delegated?: { [key: string]: unknown } | null | undefined;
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
  sessionEvent?: { [key: string]: unknown } | null | undefined;
  spanId?: string | null | undefined;
  timestamp: string;
  traceId?: string | null | undefined;
}

/** Converts `OpaDecisionLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const OpaDecisionLogSerializer = {
  parse(json: any, path = "$"): OpaDecisionLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "bundles",
        "decision_id",
        "delegated",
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
        "session_event",
        "span_id",
        "timestamp",
        "trace_id",
      ]),
      bundles:
        json["bundles"] != null
          ? decodeMap(json["bundles"], path, "bundles", (entry: any) => entry)
          : undefined,
      decisionId: decodeString(json["decision_id"], path, "decision_id"),
      delegated:
        json["delegated"] != null
          ? decodeMap(json["delegated"], path, "delegated", (entry: any) => entry)
          : json["delegated"],
      erased:
        json["erased"] != null
          ? decodeList(
              json["erased"],
              path,
              "erased",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : json["erased"],
      gate:
        json["gate"] != null
          ? decodeMap(json["gate"], path, "gate", (entry: any) => entry)
          : json["gate"],
      gateway:
        json["gateway"] != null
          ? decodeMap(json["gateway"], path, "gateway", (entry: any) => entry)
          : json["gateway"],
      input:
        json["input"] != null
          ? decodeMap(json["input"], path, "input", (entry: any) => entry)
          : undefined,
      labels: decodeMap(json["labels"], path, "labels", (entry: any) => entry),
      masked:
        json["masked"] != null
          ? decodeList(
              json["masked"],
              path,
              "masked",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : json["masked"],
      metrics:
        json["metrics"] != null
          ? decodeMap(json["metrics"], path, "metrics", (entry: any) => entry)
          : json["metrics"],
      ndBuiltinCache:
        json["nd_builtin_cache"] != null
          ? decodeBoolean(json["nd_builtin_cache"], path, "nd_builtin_cache")
          : json["nd_builtin_cache"],
      path: decodeString(json["path"], path, "path"),
      query:
        json["query"] != null
          ? decodeString(json["query"], path, "query")
          : json["query"],
      reqId:
        json["req_id"] != null
          ? decodeInteger(json["req_id"], path, "req_id")
          : json["req_id"],
      requestContext:
        json["request_context"] != null
          ? decodeMap(
              json["request_context"],
              path,
              "request_context",
              (entry: any) => entry
            )
          : json["request_context"],
      requestedBy: decodeString(json["requested_by"], path, "requested_by"),
      result:
        json["result"] != null
          ? decodeMap(json["result"], path, "result", (entry: any) => entry)
          : json["result"],
      sessionEvent:
        json["session_event"] != null
          ? decodeMap(json["session_event"], path, "session_event", (entry: any) => entry)
          : json["session_event"],
      spanId:
        json["span_id"] != null
          ? decodeString(json["span_id"], path, "span_id")
          : json["span_id"],
      timestamp: decodeString(json["timestamp"], path, "timestamp"),
      traceId:
        json["trace_id"] != null
          ? decodeString(json["trace_id"], path, "trace_id")
          : json["trace_id"],
    };
  },

  serialize(value: OpaDecisionLog): any {
    return {
      ...extraProperties(value, [
        "bundles",
        "decisionId",
        "delegated",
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
        "sessionEvent",
        "spanId",
        "timestamp",
        "traceId",
      ]),
      bundles: value.bundles,
      decision_id: value.decisionId,
      delegated: value.delegated,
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
      session_event: value.sessionEvent,
      span_id: value.spanId,
      timestamp: value.timestamp,
      trace_id: value.traceId,
    };
  },
};
