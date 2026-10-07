// this file is @generated
import { extraProperties } from "../json.js";
/** Token totals grouped by model. */
export interface ModelUsage {
  inputTokens: number;
  model: string;
  outputTokens: number;
  requestCount: number;
}

/** Converts `ModelUsage` values from (`parse`) and to (`serialize`) their JSON form. */
export const ModelUsageSerializer = {
  parse(json: any): ModelUsage {
    return {
      ...extraProperties(json, [
        "input_tokens",
        "model",
        "output_tokens",
        "request_count",
      ]),
      inputTokens: json["input_tokens"],
      model: json["model"],
      outputTokens: json["output_tokens"],
      requestCount: json["request_count"],
    };
  },

  serialize(value: ModelUsage): any {
    return {
      ...extraProperties(value, ["inputTokens", "model", "outputTokens", "requestCount"]),
      input_tokens: value.inputTokens,
      model: value.model,
      output_tokens: value.outputTokens,
      request_count: value.requestCount,
    };
  },
};
