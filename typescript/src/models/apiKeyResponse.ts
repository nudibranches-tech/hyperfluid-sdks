// this file is @generated
import { extraProperties } from "../json.js";
import {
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
  /** What the gateway enforces: the tighter of the two above, per axis. */
  effectiveMaxLlmRpm?: number | null | undefined;
  effectiveMaxLlmTpm?: number | null | undefined;
  expiresAt?: Date | null | undefined;
  id: string;
  keyPrefix: string;
  lastUsedAt?: Date | null | undefined;
  /** This organization's own ceilings for this key (ADR-0040), editable here. */
  maxLlmRpm?: number | null | undefined;
  maxLlmTpm?: number | null | undefined;
  name: string;
  /**
   * The platform admin's cap on this key. Read-only for the tenant, and
   * shown rather than hidden: a key silently capped below what its owner
   * set would produce refusals nobody in the org could explain.
   */
  platformMaxLlmRpm?: number | null | undefined;
  platformMaxLlmTpm?: number | null | undefined;
  scopes: string[];
}

/** Converts `ApiKeyResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ApiKeyResponseSerializer = {
  parse(json: any, path = "$"): ApiKeyResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "created_at",
        "created_by",
        "effective_max_llm_rpm",
        "effective_max_llm_tpm",
        "expires_at",
        "id",
        "key_prefix",
        "last_used_at",
        "max_llm_rpm",
        "max_llm_tpm",
        "name",
        "platform_max_llm_rpm",
        "platform_max_llm_tpm",
        "scopes",
      ]),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      createdBy: decodeString(json["created_by"], path, "created_by"),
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
      id: decodeString(json["id"], path, "id"),
      keyPrefix: decodeString(json["key_prefix"], path, "key_prefix"),
      lastUsedAt:
        json["last_used_at"] != null
          ? decodeDateTime(json["last_used_at"], path, "last_used_at")
          : json["last_used_at"],
      maxLlmRpm:
        json["max_llm_rpm"] != null
          ? decodeInteger(json["max_llm_rpm"], path, "max_llm_rpm")
          : json["max_llm_rpm"],
      maxLlmTpm:
        json["max_llm_tpm"] != null
          ? decodeInteger(json["max_llm_tpm"], path, "max_llm_tpm")
          : json["max_llm_tpm"],
      name: decodeString(json["name"], path, "name"),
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
    };
  },

  serialize(value: ApiKeyResponse): any {
    return {
      ...extraProperties(value, [
        "createdAt",
        "createdBy",
        "effectiveMaxLlmRpm",
        "effectiveMaxLlmTpm",
        "expiresAt",
        "id",
        "keyPrefix",
        "lastUsedAt",
        "maxLlmRpm",
        "maxLlmTpm",
        "name",
        "platformMaxLlmRpm",
        "platformMaxLlmTpm",
        "scopes",
      ]),
      created_at: value.createdAt,
      created_by: value.createdBy,
      effective_max_llm_rpm: value.effectiveMaxLlmRpm,
      effective_max_llm_tpm: value.effectiveMaxLlmTpm,
      expires_at: value.expiresAt,
      id: value.id,
      key_prefix: value.keyPrefix,
      last_used_at: value.lastUsedAt,
      max_llm_rpm: value.maxLlmRpm,
      max_llm_tpm: value.maxLlmTpm,
      name: value.name,
      platform_max_llm_rpm: value.platformMaxLlmRpm,
      platform_max_llm_tpm: value.platformMaxLlmTpm,
      scopes: value.scopes,
    };
  },
};
