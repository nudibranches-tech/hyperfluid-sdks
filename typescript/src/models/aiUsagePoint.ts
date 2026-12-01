// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeInteger, decodeObject } from "../decode.js";

export interface AiUsagePoint {
  inputTokens: number;
  outputTokens: number;
  requestCount: number;
  ts: Date;
}

/** Converts `AiUsagePoint` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiUsagePointSerializer = {
  parse(json: any, path = "$"): AiUsagePoint {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["input_tokens", "output_tokens", "request_count", "ts"]),
      inputTokens: decodeInteger(json["input_tokens"], path, "input_tokens"),
      outputTokens: decodeInteger(json["output_tokens"], path, "output_tokens"),
      requestCount: decodeInteger(json["request_count"], path, "request_count"),
      ts: decodeDateTime(json["ts"], path, "ts"),
    };
  },

  serialize(value: AiUsagePoint): any {
    return {
      ...extraProperties(value, ["inputTokens", "outputTokens", "requestCount", "ts"]),
      input_tokens: value.inputTokens,
      output_tokens: value.outputTokens,
      request_count: value.requestCount,
      ts: value.ts,
    };
  },
};
