// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/** Token totals grouped by model. */
export interface ModelUsage {
  /** Decisions this model answered in the window. */
  decisions: number;
  inputTokens: number;
  model: string;
  outputTokens: number;
  requestCount: number;
}

/** Converts `ModelUsage` values from (`parse`) and to (`serialize`) their JSON form. */
export const ModelUsageSerializer = {
  parse(json: any, path = "$"): ModelUsage {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "decisions",
        "input_tokens",
        "model",
        "output_tokens",
        "request_count",
      ]),
      decisions: decodeInteger(json["decisions"], path, "decisions"),
      inputTokens: decodeInteger(json["input_tokens"], path, "input_tokens"),
      model: decodeString(json["model"], path, "model"),
      outputTokens: decodeInteger(json["output_tokens"], path, "output_tokens"),
      requestCount: decodeInteger(json["request_count"], path, "request_count"),
    };
  },

  serialize(value: ModelUsage): any {
    return {
      ...extraProperties(value, [
        "decisions",
        "inputTokens",
        "model",
        "outputTokens",
        "requestCount",
      ]),
      decisions: value.decisions,
      input_tokens: value.inputTokens,
      model: value.model,
      output_tokens: value.outputTokens,
      request_count: value.requestCount,
    };
  },
};
