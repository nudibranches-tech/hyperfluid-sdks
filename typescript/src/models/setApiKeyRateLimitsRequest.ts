// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject, decodeString } from "../decode.js";
/**
 * Replace this key's tenant-set rate ceilings. Sent whole, never merged: an
 * absent (or null) axis CLEARS that ceiling, because clearing one is exactly
 * the operation an admin performs to loosen a limit and a merge patch would
 * read it as "leave it alone" (the same rule ADR-0039 applies to policies).
 *
 * The LLM token budget fields (ADR-0084) behave the other way round: omitted
 * is KEPT, so a client that predates them cannot wipe a budget by saving a
 * rate limit, and an explicit `null` clears a budget or the lane.
 */
export interface SetApiKeyRateLimitsRequest {
  /**
   * The lane (`interactive` or `batch`) the key's calls take when the call
   * names none. Omitted: kept; `null`: cleared.
   */
  defaultLane?: string | null | undefined;
  maxLlmRpm?: number | null | undefined;
  maxLlmTpm?: number | null | undefined;
  /**
   * Tokens this key may count per calendar month. Same rules as
   * `slot_tokens`.
   */
  monthTokens?: number | null | undefined;
  /** Refuse the key outside the off-peak windows. Omitted: kept. */
  offPeakOnly?: boolean | null | undefined;
  /**
   * Tokens this key may count per 2h slot, stored as the organization's own
   * `api_key` budget. Positive and not above the contract. Omitted: kept;
   * `null`: removed.
   */
  slotTokens?: number | null | undefined;
}

/** Converts `SetApiKeyRateLimitsRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const SetApiKeyRateLimitsRequestSerializer = {
  parse(json: any, path = "$"): SetApiKeyRateLimitsRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "default_lane",
        "max_llm_rpm",
        "max_llm_tpm",
        "month_tokens",
        "off_peak_only",
        "slot_tokens",
      ]),
      defaultLane:
        json["default_lane"] != null
          ? decodeString(json["default_lane"], path, "default_lane")
          : json["default_lane"],
      maxLlmRpm:
        json["max_llm_rpm"] != null
          ? decodeInteger(json["max_llm_rpm"], path, "max_llm_rpm")
          : json["max_llm_rpm"],
      maxLlmTpm:
        json["max_llm_tpm"] != null
          ? decodeInteger(json["max_llm_tpm"], path, "max_llm_tpm")
          : json["max_llm_tpm"],
      monthTokens:
        json["month_tokens"] != null
          ? decodeInteger(json["month_tokens"], path, "month_tokens")
          : json["month_tokens"],
      offPeakOnly:
        json["off_peak_only"] != null
          ? decodeBoolean(json["off_peak_only"], path, "off_peak_only")
          : json["off_peak_only"],
      slotTokens:
        json["slot_tokens"] != null
          ? decodeInteger(json["slot_tokens"], path, "slot_tokens")
          : json["slot_tokens"],
    };
  },

  serialize(value: SetApiKeyRateLimitsRequest): any {
    return {
      ...extraProperties(value, [
        "defaultLane",
        "maxLlmRpm",
        "maxLlmTpm",
        "monthTokens",
        "offPeakOnly",
        "slotTokens",
      ]),
      default_lane: value.defaultLane,
      max_llm_rpm: value.maxLlmRpm,
      max_llm_tpm: value.maxLlmTpm,
      month_tokens: value.monthTokens,
      off_peak_only: value.offPeakOnly,
      slot_tokens: value.slotTokens,
    };
  },
};
