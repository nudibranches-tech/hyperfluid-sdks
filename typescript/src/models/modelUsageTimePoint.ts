// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/**
 * One point of the consumption-over-time series, for a single model.
 *
 * `ts` is the bucket timestamp (unix secs): the bucket start for History, the
 * step end for Realtime. The bucket width is in the `x-usage-step-seconds`
 * response header. A bucket carries one point per model that
 * saw traffic, so the chart can draw a series per model; a model with no usage
 * in a bucket is simply absent from it.
 */
export interface ModelUsageTimePoint {
  inputTokens: number;
  model: string;
  outputTokens: number;
  ts: number;
}

/** Converts `ModelUsageTimePoint` values from (`parse`) and to (`serialize`) their JSON form. */
export const ModelUsageTimePointSerializer = {
  parse(json: any, path = "$"): ModelUsageTimePoint {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["input_tokens", "model", "output_tokens", "ts"]),
      inputTokens: decodeInteger(json["input_tokens"], path, "input_tokens"),
      model: decodeString(json["model"], path, "model"),
      outputTokens: decodeInteger(json["output_tokens"], path, "output_tokens"),
      ts: decodeInteger(json["ts"], path, "ts"),
    };
  },

  serialize(value: ModelUsageTimePoint): any {
    return {
      ...extraProperties(value, ["inputTokens", "model", "outputTokens", "ts"]),
      input_tokens: value.inputTokens,
      model: value.model,
      output_tokens: value.outputTokens,
      ts: value.ts,
    };
  },
};
