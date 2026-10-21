// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";
/** Aggregate token totals for a query window. */
export interface UsageSummary {
  inputTokens: number;
  outputTokens: number;
  requestCount: number;
  totalTokens: number;
}

/** Converts `UsageSummary` values from (`parse`) and to (`serialize`) their JSON form. */
export const UsageSummarySerializer = {
  parse(json: any, path = "$"): UsageSummary {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "input_tokens",
        "output_tokens",
        "request_count",
        "total_tokens",
      ]),
      inputTokens: decodeInteger(json["input_tokens"], path, "input_tokens"),
      outputTokens: decodeInteger(json["output_tokens"], path, "output_tokens"),
      requestCount: decodeInteger(json["request_count"], path, "request_count"),
      totalTokens: decodeInteger(json["total_tokens"], path, "total_tokens"),
    };
  },

  serialize(value: UsageSummary): any {
    return {
      ...extraProperties(value, [
        "inputTokens",
        "outputTokens",
        "requestCount",
        "totalTokens",
      ]),
      input_tokens: value.inputTokens,
      output_tokens: value.outputTokens,
      request_count: value.requestCount,
      total_tokens: value.totalTokens,
    };
  },
};
