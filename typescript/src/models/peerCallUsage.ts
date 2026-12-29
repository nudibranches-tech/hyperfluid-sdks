// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/** What a call used, and how that is known. */
export interface PeerCallUsage {
  cachedTokens?: number | null | undefined;
  completionTokens?: number | undefined;
  /**
   * `reported` by the engine, `estimated`, `interrupted`, `abandoned`,
   * `not_metered` or `unanswered`.
   */
  counted: string;
  promptTokens?: number | undefined;
  quantity?: number | undefined;
  /**
   * `documents`, `characters`, `images` or `audio_seconds`, for a call that
   * is not counted in tokens.
   */
  unit?: string | null | undefined;
}

/** Converts `PeerCallUsage` values from (`parse`) and to (`serialize`) their JSON form. */
export const PeerCallUsageSerializer = {
  parse(json: any, path = "$"): PeerCallUsage {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "cached_tokens",
        "completion_tokens",
        "counted",
        "prompt_tokens",
        "quantity",
        "unit",
      ]),
      cachedTokens:
        json["cached_tokens"] != null
          ? decodeInteger(json["cached_tokens"], path, "cached_tokens")
          : json["cached_tokens"],
      completionTokens:
        json["completion_tokens"] != null
          ? decodeInteger(json["completion_tokens"], path, "completion_tokens")
          : undefined,
      counted: decodeString(json["counted"], path, "counted"),
      promptTokens:
        json["prompt_tokens"] != null
          ? decodeInteger(json["prompt_tokens"], path, "prompt_tokens")
          : undefined,
      quantity:
        json["quantity"] != null
          ? decodeInteger(json["quantity"], path, "quantity")
          : undefined,
      unit:
        json["unit"] != null ? decodeString(json["unit"], path, "unit") : json["unit"],
    };
  },

  serialize(value: PeerCallUsage): any {
    return {
      ...extraProperties(value, [
        "cachedTokens",
        "completionTokens",
        "counted",
        "promptTokens",
        "quantity",
        "unit",
      ]),
      cached_tokens: value.cachedTokens,
      completion_tokens: value.completionTokens,
      counted: value.counted,
      prompt_tokens: value.promptTokens,
      quantity: value.quantity,
      unit: value.unit,
    };
  },
};
