// this file is @generated
import { extraProperties } from "../json.js";
/**
 * Replace this key's tenant-set rate ceilings. Sent whole, never merged: an
 * absent (or null) axis CLEARS that ceiling, because clearing one is exactly
 * the operation an admin performs to loosen a limit and a merge patch would
 * read it as "leave it alone" (the same rule ADR-0039 applies to policies).
 */
export interface SetApiKeyRateLimitsRequest {
  maxLlmRpm?: number | null | undefined;
  maxLlmTpm?: number | null | undefined;
}

/** Converts `SetApiKeyRateLimitsRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const SetApiKeyRateLimitsRequestSerializer = {
  parse(json: any): SetApiKeyRateLimitsRequest {
    return {
      ...extraProperties(json, ["max_llm_rpm", "max_llm_tpm"]),
      maxLlmRpm: json["max_llm_rpm"],
      maxLlmTpm: json["max_llm_tpm"],
    };
  },

  serialize(value: SetApiKeyRateLimitsRequest): any {
    return {
      ...extraProperties(value, ["maxLlmRpm", "maxLlmTpm"]),
      max_llm_rpm: value.maxLlmRpm,
      max_llm_tpm: value.maxLlmTpm,
    };
  },
};
