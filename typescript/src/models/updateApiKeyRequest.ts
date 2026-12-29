// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeList,
  decodeObject,
  decodeString,
} from "../decode.js";
/**
 * Change a key. Every field follows one rule: omitted = unchanged, `null` =
 * removed, a value = set. The two rate ceilings move independently: sending
 * one leaves the other as it is.
 */
export interface UpdateApiKeyRequest {
  /**
   * The lane (`interactive` or `batch`) the key's calls take when the call
   * names none.
   */
  defaultLane?: string | null | undefined;
  /** This organization's own requests-per-minute ceiling for the key. */
  maxLlmRpm?: number | null | undefined;
  /** This organization's own tokens-per-minute ceiling for the key. */
  maxLlmTpm?: number | null | undefined;
  /**
   * Tokens this key may count per calendar month. Same rules as
   * `slot_tokens`.
   */
  monthTokens?: number | null | undefined;
  /**
   * The new name. A key cannot lose its name: `null` is refused (400), and
   * so is a name reserved for keys the platform manages. A key the platform
   * manages (`managed` on the key) cannot be renamed (409).
   */
  name?: string | null | undefined;
  /**
   * Refuse the key outside the off-peak windows. A flag has no "removed"
   * state: `null` reads as omitted.
   */
  offPeakOnly?: boolean | null | undefined;
  /**
   * What the key may call, replacing the whole list: `model:*` or
   * `model:<name>` for models, `mcp:<server>` or `mcp:<server>/<tool>` for
   * tool servers. A key cannot have none: `null` and an empty list are
   * refused (400). Every tool server named needs `mcp_server:invoke` on it
   * (403 without it). Refused for a managed key (409), like `name`.
   */
  scopes?: string[] | null | undefined;
  /**
   * Tokens this organization key may count per 2h slot, stored as the
   * organization's own `api_key` budget. Same rules as on creation; `null`
   * removes it, on a personal key too.
   */
  slotTokens?: number | null | undefined;
}

/** Converts `UpdateApiKeyRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateApiKeyRequestSerializer = {
  parse(json: any, path = "$"): UpdateApiKeyRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "default_lane",
        "max_llm_rpm",
        "max_llm_tpm",
        "month_tokens",
        "name",
        "off_peak_only",
        "scopes",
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
      name:
        json["name"] != null ? decodeString(json["name"], path, "name") : json["name"],
      offPeakOnly:
        json["off_peak_only"] != null
          ? decodeBoolean(json["off_peak_only"], path, "off_peak_only")
          : json["off_peak_only"],
      scopes:
        json["scopes"] != null
          ? decodeList(
              json["scopes"],
              path,
              "scopes",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : json["scopes"],
      slotTokens:
        json["slot_tokens"] != null
          ? decodeInteger(json["slot_tokens"], path, "slot_tokens")
          : json["slot_tokens"],
    };
  },

  serialize(value: UpdateApiKeyRequest): any {
    return {
      ...extraProperties(value, [
        "defaultLane",
        "maxLlmRpm",
        "maxLlmTpm",
        "monthTokens",
        "name",
        "offPeakOnly",
        "scopes",
        "slotTokens",
      ]),
      default_lane: value.defaultLane,
      max_llm_rpm: value.maxLlmRpm,
      max_llm_tpm: value.maxLlmTpm,
      month_tokens: value.monthTokens,
      name: value.name,
      off_peak_only: value.offPeakOnly,
      scopes: value.scopes,
      slot_tokens: value.slotTokens,
    };
  },
};
