// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/**
 * Token totals grouped by principal. `principal_type` is `"api_key"` |
 * `"service_account"` | `"user"` | `"unknown"`; `principal_id` is the
 * principal's console DB row id (or `"unknown"`). `name` is `None` for the
 * unknown sentinel or a principal that has since been deleted; `key_prefix` is
 * populated for API-key principals only.
 */
export interface PrincipalUsage {
  /** Seconds of audio this principal sent in the window. */
  audioSeconds: number;
  /** Decisions this principal asked in the window. */
  decisions: number;
  inputTokens: number;
  keyPrefix?: string | null | undefined;
  name?: string | null | undefined;
  outputTokens: number;
  principalId: string;
  principalType: string;
  requestCount: number;
}

/** Converts `PrincipalUsage` values from (`parse`) and to (`serialize`) their JSON form. */
export const PrincipalUsageSerializer = {
  parse(json: any, path = "$"): PrincipalUsage {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "audio_seconds",
        "decisions",
        "input_tokens",
        "key_prefix",
        "name",
        "output_tokens",
        "principal_id",
        "principal_type",
        "request_count",
      ]),
      audioSeconds: decodeInteger(json["audio_seconds"], path, "audio_seconds"),
      decisions: decodeInteger(json["decisions"], path, "decisions"),
      inputTokens: decodeInteger(json["input_tokens"], path, "input_tokens"),
      keyPrefix:
        json["key_prefix"] != null
          ? decodeString(json["key_prefix"], path, "key_prefix")
          : json["key_prefix"],
      name:
        json["name"] != null ? decodeString(json["name"], path, "name") : json["name"],
      outputTokens: decodeInteger(json["output_tokens"], path, "output_tokens"),
      principalId: decodeString(json["principal_id"], path, "principal_id"),
      principalType: decodeString(json["principal_type"], path, "principal_type"),
      requestCount: decodeInteger(json["request_count"], path, "request_count"),
    };
  },

  serialize(value: PrincipalUsage): any {
    return {
      ...extraProperties(value, [
        "audioSeconds",
        "decisions",
        "inputTokens",
        "keyPrefix",
        "name",
        "outputTokens",
        "principalId",
        "principalType",
        "requestCount",
      ]),
      audio_seconds: value.audioSeconds,
      decisions: value.decisions,
      input_tokens: value.inputTokens,
      key_prefix: value.keyPrefix,
      name: value.name,
      output_tokens: value.outputTokens,
      principal_id: value.principalId,
      principal_type: value.principalType,
      request_count: value.requestCount,
    };
  },
};
