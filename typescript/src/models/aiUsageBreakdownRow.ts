// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeNumber,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type AiUsageModelKind, AiUsageModelKindSerializer } from "./aiUsageModelKind.js";
import {
  type AiUsagePrincipalType,
  AiUsagePrincipalTypeSerializer,
} from "./aiUsagePrincipalType.js";

export interface AiUsageBreakdownRow {
  /**
   * Prompt tokens served from cache. `null` when nothing
   * reported in the window, and on the hourly source.
   */
  cachedInputTokens?: number | null | undefined;
  /** 4xx answers, guardrail blocks included. `null` on the hourly source. */
  clientErrorCount?: number | null | undefined;
  decisions: number;
  /** `null` on the hourly source. */
  errorCount?: number | null | undefined;
  inputTokens: number;
  key: string;
  kind?: (AiUsageModelKind | (string & {})) | null | undefined;
  label: string;
  /** `null` on the hourly source. */
  latencyP95Ms?: number | null | undefined;
  organizationId?: string | null | undefined;
  organizationName?: string | null | undefined;
  outputTokens: number;
  principalId?: string | null | undefined;
  principalType?: (AiUsagePrincipalType | (string & {})) | null | undefined;
  requestCount: number;
  /** 5xx answers and upstream failures. `null` on the hourly source. */
  serverErrorCount?: number | null | undefined;
  /** Organization slug, or the key prefix of an API key. */
  sublabel?: string | null | undefined;
}

/** Converts `AiUsageBreakdownRow` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiUsageBreakdownRowSerializer = {
  parse(json: any, path = "$"): AiUsageBreakdownRow {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "cached_input_tokens",
        "client_error_count",
        "decisions",
        "error_count",
        "input_tokens",
        "key",
        "kind",
        "label",
        "latency_p95_ms",
        "organization_id",
        "organization_name",
        "output_tokens",
        "principal_id",
        "principal_type",
        "request_count",
        "server_error_count",
        "sublabel",
      ]),
      cachedInputTokens:
        json["cached_input_tokens"] != null
          ? decodeInteger(json["cached_input_tokens"], path, "cached_input_tokens")
          : json["cached_input_tokens"],
      clientErrorCount:
        json["client_error_count"] != null
          ? decodeInteger(json["client_error_count"], path, "client_error_count")
          : json["client_error_count"],
      decisions: decodeInteger(json["decisions"], path, "decisions"),
      errorCount:
        json["error_count"] != null
          ? decodeInteger(json["error_count"], path, "error_count")
          : json["error_count"],
      inputTokens: decodeInteger(json["input_tokens"], path, "input_tokens"),
      key: decodeString(json["key"], path, "key"),
      kind:
        json["kind"] != null
          ? AiUsageModelKindSerializer.parse(json["kind"], decodePath(path, "kind"))
          : json["kind"],
      label: decodeString(json["label"], path, "label"),
      latencyP95Ms:
        json["latency_p95_ms"] != null
          ? decodeNumber(json["latency_p95_ms"], path, "latency_p95_ms")
          : json["latency_p95_ms"],
      organizationId:
        json["organization_id"] != null
          ? decodeString(json["organization_id"], path, "organization_id")
          : json["organization_id"],
      organizationName:
        json["organization_name"] != null
          ? decodeString(json["organization_name"], path, "organization_name")
          : json["organization_name"],
      outputTokens: decodeInteger(json["output_tokens"], path, "output_tokens"),
      principalId:
        json["principal_id"] != null
          ? decodeString(json["principal_id"], path, "principal_id")
          : json["principal_id"],
      principalType:
        json["principal_type"] != null
          ? AiUsagePrincipalTypeSerializer.parse(
              json["principal_type"],
              decodePath(path, "principal_type")
            )
          : json["principal_type"],
      requestCount: decodeInteger(json["request_count"], path, "request_count"),
      serverErrorCount:
        json["server_error_count"] != null
          ? decodeInteger(json["server_error_count"], path, "server_error_count")
          : json["server_error_count"],
      sublabel:
        json["sublabel"] != null
          ? decodeString(json["sublabel"], path, "sublabel")
          : json["sublabel"],
    };
  },

  serialize(value: AiUsageBreakdownRow): any {
    return {
      ...extraProperties(value, [
        "cachedInputTokens",
        "clientErrorCount",
        "decisions",
        "errorCount",
        "inputTokens",
        "key",
        "kind",
        "label",
        "latencyP95Ms",
        "organizationId",
        "organizationName",
        "outputTokens",
        "principalId",
        "principalType",
        "requestCount",
        "serverErrorCount",
        "sublabel",
      ]),
      cached_input_tokens: value.cachedInputTokens,
      client_error_count: value.clientErrorCount,
      decisions: value.decisions,
      error_count: value.errorCount,
      input_tokens: value.inputTokens,
      key: value.key,
      kind:
        value.kind != null
          ? AiUsageModelKindSerializer.serialize(value.kind)
          : value.kind,
      label: value.label,
      latency_p95_ms: value.latencyP95Ms,
      organization_id: value.organizationId,
      organization_name: value.organizationName,
      output_tokens: value.outputTokens,
      principal_id: value.principalId,
      principal_type:
        value.principalType != null
          ? AiUsagePrincipalTypeSerializer.serialize(value.principalType)
          : value.principalType,
      request_count: value.requestCount,
      server_error_count: value.serverErrorCount,
      sublabel: value.sublabel,
    };
  },
};
