// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeObject,
  decodeString,
} from "../decode.js";

export interface ApiKeyResponse {
  createdAt: Date;
  /**
   * The Keycloak subject of the member who created the key. Only the
   * creator may ask for a higher limit on it (ADR-0077,
   * `API_KEY_NOT_OWNED`), so the console compares it with the reader's.
   */
  createdBy: string;
  /**
   * The data tags bound to the key at creation (ADR-0098). Fixed for the
   * life of the key.
   */
  dataTags?: string[] | undefined;
  /**
   * The lane (`interactive` or `batch`) the key's calls take when the call
   * names none.
   */
  defaultLane?: string | null | undefined;
  /** What the gateway enforces: the tighter of the two above, per axis. */
  effectiveMaxLlmRpm?: number | null | undefined;
  effectiveMaxLlmTpm?: number | null | undefined;
  expiresAt?: Date | null | undefined;
  /**
   * The environment the key is bound to (ADR-0084 D14). Absent: the key
   * counts under the `unassigned` environment.
   */
  harborId?: string | null | undefined;
  id: string;
  keyPrefix: string;
  lastUsedAt?: Date | null | undefined;
  /**
   * The platform minted this key and finds it again by its name (a
   * workstation's, an agent's, a pipeline's...): the name cannot be changed.
   */
  managed?: boolean | undefined;
  /** This organization's own ceilings for this key (ADR-0040), editable here. */
  maxLlmRpm?: number | null | undefined;
  maxLlmTpm?: number | null | undefined;
  /** The organization's own month budget on this key, in counted tokens. */
  monthTokens?: number | null | undefined;
  name: string;
  /**
   * The key is refused outside the off-peak windows. The key's own flag: a
   * pipeline's restriction, which a tenant cannot change, is not shown here.
   */
  offPeakOnly?: boolean | undefined;
  /**
   * The creator's name on the organization listing; `None` there when no
   * member of the organization holds that subject or has a name, and on
   * every other response.
   */
  ownerName?: string | null | undefined;
  /**
   * A personal key acts for its creator: its traffic also counts against
   * their user token budget. An organization key is limited on its own.
   */
  personal?: boolean | undefined;
  /**
   * The platform admin's cap on this key. Read-only for the tenant, and
   * shown rather than hidden: a key silently capped below what its owner
   * set would produce refusals nobody in the org could explain.
   */
  platformMaxLlmRpm?: number | null | undefined;
  platformMaxLlmTpm?: number | null | undefined;
  scopes: string[];
  /** The organization's own slot budget on this key, in counted tokens. */
  slotTokens?: number | null | undefined;
}

/** Converts `ApiKeyResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ApiKeyResponseSerializer = {
  parse(json: any, path = "$"): ApiKeyResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "created_at",
        "created_by",
        "data_tags",
        "default_lane",
        "effective_max_llm_rpm",
        "effective_max_llm_tpm",
        "expires_at",
        "harbor_id",
        "id",
        "key_prefix",
        "last_used_at",
        "managed",
        "max_llm_rpm",
        "max_llm_tpm",
        "month_tokens",
        "name",
        "off_peak_only",
        "owner_name",
        "personal",
        "platform_max_llm_rpm",
        "platform_max_llm_tpm",
        "scopes",
        "slot_tokens",
      ]),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      createdBy: decodeString(json["created_by"], path, "created_by"),
      dataTags:
        json["data_tags"] != null
          ? decodeList(
              json["data_tags"],
              path,
              "data_tags",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      defaultLane:
        json["default_lane"] != null
          ? decodeString(json["default_lane"], path, "default_lane")
          : json["default_lane"],
      effectiveMaxLlmRpm:
        json["effective_max_llm_rpm"] != null
          ? decodeInteger(json["effective_max_llm_rpm"], path, "effective_max_llm_rpm")
          : json["effective_max_llm_rpm"],
      effectiveMaxLlmTpm:
        json["effective_max_llm_tpm"] != null
          ? decodeInteger(json["effective_max_llm_tpm"], path, "effective_max_llm_tpm")
          : json["effective_max_llm_tpm"],
      expiresAt:
        json["expires_at"] != null
          ? decodeDateTime(json["expires_at"], path, "expires_at")
          : json["expires_at"],
      harborId:
        json["harbor_id"] != null
          ? decodeString(json["harbor_id"], path, "harbor_id")
          : json["harbor_id"],
      id: decodeString(json["id"], path, "id"),
      keyPrefix: decodeString(json["key_prefix"], path, "key_prefix"),
      lastUsedAt:
        json["last_used_at"] != null
          ? decodeDateTime(json["last_used_at"], path, "last_used_at")
          : json["last_used_at"],
      managed:
        json["managed"] != null
          ? decodeBoolean(json["managed"], path, "managed")
          : undefined,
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
          : undefined,
      ownerName:
        json["owner_name"] != null
          ? decodeString(json["owner_name"], path, "owner_name")
          : json["owner_name"],
      personal:
        json["personal"] != null
          ? decodeBoolean(json["personal"], path, "personal")
          : undefined,
      platformMaxLlmRpm:
        json["platform_max_llm_rpm"] != null
          ? decodeInteger(json["platform_max_llm_rpm"], path, "platform_max_llm_rpm")
          : json["platform_max_llm_rpm"],
      platformMaxLlmTpm:
        json["platform_max_llm_tpm"] != null
          ? decodeInteger(json["platform_max_llm_tpm"], path, "platform_max_llm_tpm")
          : json["platform_max_llm_tpm"],
      scopes: decodeList(
        json["scopes"],
        path,
        "scopes",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      slotTokens:
        json["slot_tokens"] != null
          ? decodeInteger(json["slot_tokens"], path, "slot_tokens")
          : json["slot_tokens"],
    };
  },

  serialize(value: ApiKeyResponse): any {
    return {
      ...extraProperties(value, [
        "createdAt",
        "createdBy",
        "dataTags",
        "defaultLane",
        "effectiveMaxLlmRpm",
        "effectiveMaxLlmTpm",
        "expiresAt",
        "harborId",
        "id",
        "keyPrefix",
        "lastUsedAt",
        "managed",
        "maxLlmRpm",
        "maxLlmTpm",
        "monthTokens",
        "name",
        "offPeakOnly",
        "ownerName",
        "personal",
        "platformMaxLlmRpm",
        "platformMaxLlmTpm",
        "scopes",
        "slotTokens",
      ]),
      created_at: value.createdAt,
      created_by: value.createdBy,
      data_tags: value.dataTags,
      default_lane: value.defaultLane,
      effective_max_llm_rpm: value.effectiveMaxLlmRpm,
      effective_max_llm_tpm: value.effectiveMaxLlmTpm,
      expires_at: value.expiresAt,
      harbor_id: value.harborId,
      id: value.id,
      key_prefix: value.keyPrefix,
      last_used_at: value.lastUsedAt,
      managed: value.managed,
      max_llm_rpm: value.maxLlmRpm,
      max_llm_tpm: value.maxLlmTpm,
      month_tokens: value.monthTokens,
      name: value.name,
      off_peak_only: value.offPeakOnly,
      owner_name: value.ownerName,
      personal: value.personal,
      platform_max_llm_rpm: value.platformMaxLlmRpm,
      platform_max_llm_tpm: value.platformMaxLlmTpm,
      scopes: value.scopes,
      slot_tokens: value.slotTokens,
    };
  },
};
