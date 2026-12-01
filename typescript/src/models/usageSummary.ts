// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath } from "../decode.js";
import { type UsageSource, UsageSourceSerializer } from "./usageSource.js";
/** Aggregate token totals for a query window. */
export interface UsageSummary {
  /** Seconds of audio transcribed in the window. */
  audioSeconds: number;
  /**
   * Decisions answered in the window: one per question of a successful
   * decision request.
   */
  decisions: number;
  inputTokens: number;
  outputTokens: number;
  requestCount: number;
  source: UsageSource | (string & {});
  totalTokens: number;
}

/** Converts `UsageSummary` values from (`parse`) and to (`serialize`) their JSON form. */
export const UsageSummarySerializer = {
  parse(json: any, path = "$"): UsageSummary {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "audio_seconds",
        "decisions",
        "input_tokens",
        "output_tokens",
        "request_count",
        "source",
        "total_tokens",
      ]),
      audioSeconds: decodeInteger(json["audio_seconds"], path, "audio_seconds"),
      decisions: decodeInteger(json["decisions"], path, "decisions"),
      inputTokens: decodeInteger(json["input_tokens"], path, "input_tokens"),
      outputTokens: decodeInteger(json["output_tokens"], path, "output_tokens"),
      requestCount: decodeInteger(json["request_count"], path, "request_count"),
      source: UsageSourceSerializer.parse(json["source"], decodePath(path, "source")),
      totalTokens: decodeInteger(json["total_tokens"], path, "total_tokens"),
    };
  },

  serialize(value: UsageSummary): any {
    return {
      ...extraProperties(value, [
        "audioSeconds",
        "decisions",
        "inputTokens",
        "outputTokens",
        "requestCount",
        "source",
        "totalTokens",
      ]),
      audio_seconds: value.audioSeconds,
      decisions: value.decisions,
      input_tokens: value.inputTokens,
      output_tokens: value.outputTokens,
      request_count: value.requestCount,
      source: UsageSourceSerializer.serialize(value.source),
      total_tokens: value.totalTokens,
    };
  },
};
