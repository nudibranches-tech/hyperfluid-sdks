// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";

export interface HelmConversionUsageResponse {
  cacheCreationInputTokens: number;
  cacheReadInputTokens: number;
  inputTokens: number;
  outputTokens: number;
  requests: number;
}

/** Converts `HelmConversionUsageResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const HelmConversionUsageResponseSerializer = {
  parse(json: any, path = "$"): HelmConversionUsageResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "cache_creation_input_tokens",
        "cache_read_input_tokens",
        "input_tokens",
        "output_tokens",
        "requests",
      ]),
      cacheCreationInputTokens: decodeInteger(
        json["cache_creation_input_tokens"],
        path,
        "cache_creation_input_tokens"
      ),
      cacheReadInputTokens: decodeInteger(
        json["cache_read_input_tokens"],
        path,
        "cache_read_input_tokens"
      ),
      inputTokens: decodeInteger(json["input_tokens"], path, "input_tokens"),
      outputTokens: decodeInteger(json["output_tokens"], path, "output_tokens"),
      requests: decodeInteger(json["requests"], path, "requests"),
    };
  },

  serialize(value: HelmConversionUsageResponse): any {
    return {
      ...extraProperties(value, [
        "cacheCreationInputTokens",
        "cacheReadInputTokens",
        "inputTokens",
        "outputTokens",
        "requests",
      ]),
      cache_creation_input_tokens: value.cacheCreationInputTokens,
      cache_read_input_tokens: value.cacheReadInputTokens,
      input_tokens: value.inputTokens,
      output_tokens: value.outputTokens,
      requests: value.requests,
    };
  },
};
