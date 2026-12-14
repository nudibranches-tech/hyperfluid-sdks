// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/** What a run read, wrote and cost. */
export interface RunUsage {
  /**
   * In millionths of a US dollar, at opencode's rates for the model; absent
   * when the model's price is unknown.
   */
  costMicros?: number | null | undefined;
  model?: string | null | undefined;
  /**
   * Read from the prompt cache. A long run that reads none resends its whole context at full
   * price every step: the cache is missing.
   */
  tokensCacheRead?: number | null | undefined;
  /** Written to the prompt cache. */
  tokensCacheWrite?: number | null | undefined;
  /**
   * What was read at full price: `tokens_in` less the cache. Absent for a run that did not
   * record its cache usage.
   */
  tokensFresh?: number | null | undefined;
  /** Every token read: fresh input and prompt cache. */
  tokensIn: number;
  /** Written: output and reasoning. */
  tokensOut: number;
}

/** Converts `RunUsage` values from (`parse`) and to (`serialize`) their JSON form. */
export const RunUsageSerializer = {
  parse(json: any, path = "$"): RunUsage {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "cost_micros",
        "model",
        "tokens_cache_read",
        "tokens_cache_write",
        "tokens_fresh",
        "tokens_in",
        "tokens_out",
      ]),
      costMicros:
        json["cost_micros"] != null
          ? decodeInteger(json["cost_micros"], path, "cost_micros")
          : json["cost_micros"],
      model:
        json["model"] != null
          ? decodeString(json["model"], path, "model")
          : json["model"],
      tokensCacheRead:
        json["tokens_cache_read"] != null
          ? decodeInteger(json["tokens_cache_read"], path, "tokens_cache_read")
          : json["tokens_cache_read"],
      tokensCacheWrite:
        json["tokens_cache_write"] != null
          ? decodeInteger(json["tokens_cache_write"], path, "tokens_cache_write")
          : json["tokens_cache_write"],
      tokensFresh:
        json["tokens_fresh"] != null
          ? decodeInteger(json["tokens_fresh"], path, "tokens_fresh")
          : json["tokens_fresh"],
      tokensIn: decodeInteger(json["tokens_in"], path, "tokens_in"),
      tokensOut: decodeInteger(json["tokens_out"], path, "tokens_out"),
    };
  },

  serialize(value: RunUsage): any {
    return {
      ...extraProperties(value, [
        "costMicros",
        "model",
        "tokensCacheRead",
        "tokensCacheWrite",
        "tokensFresh",
        "tokensIn",
        "tokensOut",
      ]),
      cost_micros: value.costMicros,
      model: value.model,
      tokens_cache_read: value.tokensCacheRead,
      tokens_cache_write: value.tokensCacheWrite,
      tokens_fresh: value.tokensFresh,
      tokens_in: value.tokensIn,
      tokens_out: value.tokensOut,
    };
  },
};
