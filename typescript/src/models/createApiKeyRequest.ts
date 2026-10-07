// this file is @generated
import { extraProperties } from "../json.js";

export interface CreateApiKeyRequest {
  expiresInDays?: number | null | undefined;
  /**
   * Optional per-key inference rate ceilings (ADR-0040) — how much of the
   * organization's own rate this key may use. Absent = no key-level ceiling;
   * the org's ceiling and the platform policy still apply.
   */
  maxLlmRpm?: number | null | undefined;
  maxLlmTpm?: number | null | undefined;
  name: string;
  scopes?: string[] | undefined;
}

/** Converts `CreateApiKeyRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateApiKeyRequestSerializer = {
  parse(json: any): CreateApiKeyRequest {
    return {
      ...extraProperties(json, [
        "expires_in_days",
        "max_llm_rpm",
        "max_llm_tpm",
        "name",
        "scopes",
      ]),
      expiresInDays: json["expires_in_days"],
      maxLlmRpm: json["max_llm_rpm"],
      maxLlmTpm: json["max_llm_tpm"],
      name: json["name"],
      scopes: json["scopes"],
    };
  },

  serialize(value: CreateApiKeyRequest): any {
    return {
      ...extraProperties(value, [
        "expiresInDays",
        "maxLlmRpm",
        "maxLlmTpm",
        "name",
        "scopes",
      ]),
      expires_in_days: value.expiresInDays,
      max_llm_rpm: value.maxLlmRpm,
      max_llm_tpm: value.maxLlmTpm,
      name: value.name,
      scopes: value.scopes,
    };
  },
};
