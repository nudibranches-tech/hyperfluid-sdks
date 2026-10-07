// this file is @generated
import { extraProperties } from "../json.js";
/**
 * One point of the consumption-over-time series, for a single principal.
 *
 * Bucket geometry matches [`ModelUsageTimePoint`]. The principal fields carry
 * the same identity and name-resolution semantics as [`PrincipalUsage`]:
 * `name` is `None` for the unknown sentinel or a since-deleted principal, and
 * `key_prefix` is populated for API keys only.
 */
export interface PrincipalUsageTimePoint {
  inputTokens: number;
  keyPrefix?: string | null | undefined;
  name?: string | null | undefined;
  outputTokens: number;
  principalId: string;
  principalType: string;
  ts: number;
}

/** Converts `PrincipalUsageTimePoint` values from (`parse`) and to (`serialize`) their JSON form. */
export const PrincipalUsageTimePointSerializer = {
  parse(json: any): PrincipalUsageTimePoint {
    return {
      ...extraProperties(json, [
        "input_tokens",
        "key_prefix",
        "name",
        "output_tokens",
        "principal_id",
        "principal_type",
        "ts",
      ]),
      inputTokens: json["input_tokens"],
      keyPrefix: json["key_prefix"],
      name: json["name"],
      outputTokens: json["output_tokens"],
      principalId: json["principal_id"],
      principalType: json["principal_type"],
      ts: json["ts"],
    };
  },

  serialize(value: PrincipalUsageTimePoint): any {
    return {
      ...extraProperties(value, [
        "inputTokens",
        "keyPrefix",
        "name",
        "outputTokens",
        "principalId",
        "principalType",
        "ts",
      ]),
      input_tokens: value.inputTokens,
      key_prefix: value.keyPrefix,
      name: value.name,
      output_tokens: value.outputTokens,
      principal_id: value.principalId,
      principal_type: value.principalType,
      ts: value.ts,
    };
  },
};
