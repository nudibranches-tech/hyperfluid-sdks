// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodeString } from "../decode.js";

export interface CreateApiKeyRequest {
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
  name: string;
  scopes?: string[] | undefined;
}

/** Converts `CreateApiKeyRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateApiKeyRequestSerializer = {
  parse(json: any, path = "$"): CreateApiKeyRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "expires_in_days",
        "harbor_id",
        "max_llm_rpm",
        "max_llm_tpm",
        "name",
        "scopes",
      ]),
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
      name: decodeString(json["name"], path, "name"),
      scopes:
        json["scopes"] != null
          ? decodeList(
              json["scopes"],
              path,
              "scopes",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
    };
  },

  serialize(value: CreateApiKeyRequest): any {
    return {
      ...extraProperties(value, [
        "expiresInDays",
        "harborId",
        "maxLlmRpm",
        "maxLlmTpm",
        "name",
        "scopes",
      ]),
      expires_in_days: value.expiresInDays,
      harbor_id: value.harborId,
      max_llm_rpm: value.maxLlmRpm,
      max_llm_tpm: value.maxLlmTpm,
      name: value.name,
      scopes: value.scopes,
    };
  },
};
