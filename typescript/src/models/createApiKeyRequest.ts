// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeList,
  decodeObject,
  decodeString,
} from "../decode.js";

export interface CreateApiKeyRequest {
  /**
   * Data tags bound to the key (ADR-0098), for example `sante`: every call
   * made with the key is served only by sites that meet what the tag
   * requires. Each matches `^[a-z0-9][a-z0-9-]{0,31}$`, at most 8. Needs
   * the `api_key:set_data_tags` permission (403 without it). Whether a tag
   * exists is the gateway's to say: an unknown tag answers
   * `400 unknown_data_tag` on the first call. Absent or empty: no tag.
   */
  dataTags?: string[] | null | undefined;
  /**
   * The lane (`interactive` or `batch`) the key's calls take when the call
   * names none.
   */
  defaultLane?: string | null | undefined;
  expiresInDays?: number | null | undefined;
  /**
   * The environment (harbor) the key is bound to, for the LLM token budgets
   * (ADR-0084 D14). It must belong to the organization, is fixed at creation,
   * and is REQUIRED once the organization has an environment-scoped token
   * budget: an unbound key would otherwise be a way out of it. Absent on an
   * organization with no such budget: the key counts under the
   * `unassigned` environment.
   */
  harborId?: string | null | undefined;
  /**
   * Optional per-key inference rate ceilings (ADR-0040) — how much of the
   * organization's own rate this key may use. Absent = no key-level ceiling;
   * the org's ceiling and the platform policy still apply.
   */
  maxLlmRpm?: number | null | undefined;
  maxLlmTpm?: number | null | undefined;
  /**
   * Tokens the key may count per calendar month. Same rules as
   * `slot_tokens`.
   */
  monthTokens?: number | null | undefined;
  name: string;
  /** Refuse the key outside the off-peak windows. */
  offPeakOnly?: boolean | null | undefined;
  /**
   * A personal key acts for the user creating it: its traffic also counts
   * against their user token budget. `false`: an organization key, for an
   * application, limited on its own, which needs
   * `api_key:create_organization_key`. Absent: personal for a user, organization
   * for a service account (which cannot hold a personal key).
   */
  personal?: boolean | null | undefined;
  scopes?: string[] | undefined;
  /**
   * Tokens an organization key may count per 2h slot, stored as the
   * organization's own `api_key` budget (ADR-0084). Positive, not above the
   * contract, its environment's budget nor the organization budget. Refused
   * on a personal key, which draws on its owner's user limit.
   */
  slotTokens?: number | null | undefined;
}

/** Converts `CreateApiKeyRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateApiKeyRequestSerializer = {
  parse(json: any, path = "$"): CreateApiKeyRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "data_tags",
        "default_lane",
        "expires_in_days",
        "harbor_id",
        "max_llm_rpm",
        "max_llm_tpm",
        "month_tokens",
        "name",
        "off_peak_only",
        "personal",
        "scopes",
        "slot_tokens",
      ]),
      dataTags:
        json["data_tags"] != null
          ? decodeList(
              json["data_tags"],
              path,
              "data_tags",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : json["data_tags"],
      defaultLane:
        json["default_lane"] != null
          ? decodeString(json["default_lane"], path, "default_lane")
          : json["default_lane"],
      expiresInDays:
        json["expires_in_days"] != null
          ? decodeInteger(json["expires_in_days"], path, "expires_in_days")
          : json["expires_in_days"],
      harborId:
        json["harbor_id"] != null
          ? decodeString(json["harbor_id"], path, "harbor_id")
          : json["harbor_id"],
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
      name: decodeString(json["name"], path, "name"),
      offPeakOnly:
        json["off_peak_only"] != null
          ? decodeBoolean(json["off_peak_only"], path, "off_peak_only")
          : json["off_peak_only"],
      personal:
        json["personal"] != null
          ? decodeBoolean(json["personal"], path, "personal")
          : json["personal"],
      scopes:
        json["scopes"] != null
          ? decodeList(
              json["scopes"],
              path,
              "scopes",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      slotTokens:
        json["slot_tokens"] != null
          ? decodeInteger(json["slot_tokens"], path, "slot_tokens")
          : json["slot_tokens"],
    };
  },

  serialize(value: CreateApiKeyRequest): any {
    return {
      ...extraProperties(value, [
        "dataTags",
        "defaultLane",
        "expiresInDays",
        "harborId",
        "maxLlmRpm",
        "maxLlmTpm",
        "monthTokens",
        "name",
        "offPeakOnly",
        "personal",
        "scopes",
        "slotTokens",
      ]),
      data_tags: value.dataTags,
      default_lane: value.defaultLane,
      expires_in_days: value.expiresInDays,
      harbor_id: value.harborId,
      max_llm_rpm: value.maxLlmRpm,
      max_llm_tpm: value.maxLlmTpm,
      month_tokens: value.monthTokens,
      name: value.name,
      off_peak_only: value.offPeakOnly,
      personal: value.personal,
      scopes: value.scopes,
      slot_tokens: value.slotTokens,
    };
  },
};
