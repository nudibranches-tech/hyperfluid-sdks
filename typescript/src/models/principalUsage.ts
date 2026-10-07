// this file is @generated
import { extraProperties } from "../json.js";
/**
 * Token totals grouped by principal. `principal_type` is `"api_key"` |
 * `"service_account"` | `"user"` | `"unknown"`; `principal_id` is the
 * principal's console DB row id (or `"unknown"`). `name` is `None` for the
 * unknown sentinel or a principal that has since been deleted; `key_prefix` is
 * populated for API-key principals only.
 */
export interface PrincipalUsage {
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
  parse(json: any): PrincipalUsage {
    return {
      ...extraProperties(json, [
        "input_tokens",
        "key_prefix",
        "name",
        "output_tokens",
        "principal_id",
        "principal_type",
        "request_count",
      ]),
      inputTokens: json["input_tokens"],
      keyPrefix: json["key_prefix"],
      name: json["name"],
      outputTokens: json["output_tokens"],
      principalId: json["principal_id"],
      principalType: json["principal_type"],
      requestCount: json["request_count"],
    };
  },

  serialize(value: PrincipalUsage): any {
    return {
      ...extraProperties(value, [
        "inputTokens",
        "keyPrefix",
        "name",
        "outputTokens",
        "principalId",
        "principalType",
        "requestCount",
      ]),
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
