// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeNumber, decodeObject, decodeString } from "../decode.js";
/**
 * How much of the model's context the conversation uses, from the last
 * assistant message's tokens.
 */
export interface CodeContextUsage {
  cacheRead: number;
  cacheWrite: number;
  /** Cost of the conversation so far, in USD, when reported. */
  cost?: number | null | undefined;
  input: number;
  /** The model's context window, when known. */
  limitTokens?: number | null | undefined;
  /** The model of the last assistant message, `<provider>/<model>`. */
  model?: string | null | undefined;
  output: number;
  reasoning: number;
  /** input + cache read + output + reasoning. */
  usedTokens: number;
}

/** Converts `CodeContextUsage` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeContextUsageSerializer = {
  parse(json: any, path = "$"): CodeContextUsage {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "cache_read",
        "cache_write",
        "cost",
        "input",
        "limit_tokens",
        "model",
        "output",
        "reasoning",
        "used_tokens",
      ]),
      cacheRead: decodeInteger(json["cache_read"], path, "cache_read"),
      cacheWrite: decodeInteger(json["cache_write"], path, "cache_write"),
      cost:
        json["cost"] != null ? decodeNumber(json["cost"], path, "cost") : json["cost"],
      input: decodeInteger(json["input"], path, "input"),
      limitTokens:
        json["limit_tokens"] != null
          ? decodeInteger(json["limit_tokens"], path, "limit_tokens")
          : json["limit_tokens"],
      model:
        json["model"] != null
          ? decodeString(json["model"], path, "model")
          : json["model"],
      output: decodeInteger(json["output"], path, "output"),
      reasoning: decodeInteger(json["reasoning"], path, "reasoning"),
      usedTokens: decodeInteger(json["used_tokens"], path, "used_tokens"),
    };
  },

  serialize(value: CodeContextUsage): any {
    return {
      ...extraProperties(value, [
        "cacheRead",
        "cacheWrite",
        "cost",
        "input",
        "limitTokens",
        "model",
        "output",
        "reasoning",
        "usedTokens",
      ]),
      cache_read: value.cacheRead,
      cache_write: value.cacheWrite,
      cost: value.cost,
      input: value.input,
      limit_tokens: value.limitTokens,
      model: value.model,
      output: value.output,
      reasoning: value.reasoning,
      used_tokens: value.usedTokens,
    };
  },
};
