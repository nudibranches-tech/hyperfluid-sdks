// this file is @generated
import { extraProperties } from "../json.js";
/** Aggregate token totals for a query window. */
export interface UsageSummary {
  inputTokens: number;
  outputTokens: number;
  requestCount: number;
  totalTokens: number;
}

/** Converts `UsageSummary` values from (`parse`) and to (`serialize`) their JSON form. */
export const UsageSummarySerializer = {
  parse(json: any): UsageSummary {
    return {
      ...extraProperties(json, [
        "input_tokens",
        "output_tokens",
        "request_count",
        "total_tokens",
      ]),
      inputTokens: json["input_tokens"],
      outputTokens: json["output_tokens"],
      requestCount: json["request_count"],
      totalTokens: json["total_tokens"],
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
