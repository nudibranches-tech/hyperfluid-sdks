// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeNumber, decodeObject } from "../decode.js";
/** Totals of one window. */
export interface AiUsageTotals {
  /** Organizations with at least one request in the window. */
  activeOrganizations: number;
  /**
   * Prompt tokens the engines served from their prefix cache,
   * from `llm_gateway_cached_prompt_tokens`. `null` when the window has no
   * such series (no engine reported), never `0`; `null` on the hourly
   * source. Billing does not read it.
   */
  cachedInputTokens?: number | null | undefined;
  /**
   * The part of `error_count` the caller caused: a 4xx, a guardrail block
   * included. `null` on the hourly source.
   */
  clientErrorCount?: number | null | undefined;
  /** Decisions answered on the public decision route. */
  decisions: number;
  /**
   * Requests that did not succeed: any `status` other than 2xx and
   * `client_disconnect`. `null` on the hourly source, which keeps no status.
   */
  errorCount?: number | null | undefined;
  inputTokens: number;
  /** `null` on the hourly source. */
  latencyP50Ms?: number | null | undefined;
  /** `null` on the hourly source. */
  latencyP95Ms?: number | null | undefined;
  outputTokens: number;
  requestCount: number;
  /**
   * The part of `error_count` the platform or the model caused: a 5xx, an
   * upstream timeout or failure. `null` on the hourly source.
   */
  serverErrorCount?: number | null | undefined;
  totalTokens: number;
  /** Time to first token. `null` on the hourly source. */
  ttftP95Ms?: number | null | undefined;
}

/** Converts `AiUsageTotals` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiUsageTotalsSerializer = {
  parse(json: any, path = "$"): AiUsageTotals {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "active_organizations",
        "cached_input_tokens",
        "client_error_count",
        "decisions",
        "error_count",
        "input_tokens",
        "latency_p50_ms",
        "latency_p95_ms",
        "output_tokens",
        "request_count",
        "server_error_count",
        "total_tokens",
        "ttft_p95_ms",
      ]),
      activeOrganizations: decodeInteger(
        json["active_organizations"],
        path,
        "active_organizations"
      ),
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
      latencyP50Ms:
        json["latency_p50_ms"] != null
          ? decodeNumber(json["latency_p50_ms"], path, "latency_p50_ms")
          : json["latency_p50_ms"],
      latencyP95Ms:
        json["latency_p95_ms"] != null
          ? decodeNumber(json["latency_p95_ms"], path, "latency_p95_ms")
          : json["latency_p95_ms"],
      outputTokens: decodeInteger(json["output_tokens"], path, "output_tokens"),
      requestCount: decodeInteger(json["request_count"], path, "request_count"),
      serverErrorCount:
        json["server_error_count"] != null
          ? decodeInteger(json["server_error_count"], path, "server_error_count")
          : json["server_error_count"],
      totalTokens: decodeInteger(json["total_tokens"], path, "total_tokens"),
      ttftP95Ms:
        json["ttft_p95_ms"] != null
          ? decodeNumber(json["ttft_p95_ms"], path, "ttft_p95_ms")
          : json["ttft_p95_ms"],
    };
  },

  serialize(value: AiUsageTotals): any {
    return {
      ...extraProperties(value, [
        "activeOrganizations",
        "cachedInputTokens",
        "clientErrorCount",
        "decisions",
        "errorCount",
        "inputTokens",
        "latencyP50Ms",
        "latencyP95Ms",
        "outputTokens",
        "requestCount",
        "serverErrorCount",
        "totalTokens",
        "ttftP95Ms",
      ]),
      active_organizations: value.activeOrganizations,
      cached_input_tokens: value.cachedInputTokens,
      client_error_count: value.clientErrorCount,
      decisions: value.decisions,
      error_count: value.errorCount,
      input_tokens: value.inputTokens,
      latency_p50_ms: value.latencyP50Ms,
      latency_p95_ms: value.latencyP95Ms,
      output_tokens: value.outputTokens,
      request_count: value.requestCount,
      server_error_count: value.serverErrorCount,
      total_tokens: value.totalTokens,
      ttft_p95_ms: value.ttftP95Ms,
    };
  },
};
