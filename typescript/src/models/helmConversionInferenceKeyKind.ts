// this file is @generated
import { decodeString } from "../decode.js";
/**
 * What an inference-key secret holds. The key proxy picks the upstream
 * header from it (`x-api-key` for an Anthropic API key, `Authorization:
 * Bearer` plus the OAuth beta header for a Claude subscription token, bearer
 * for OpenRouter), so the kind is declared, never sniffed from the value.
 */
export const HelmConversionInferenceKeyKind = {
  AnthropicApiKey: "anthropicApiKey",
  ClaudeOauthToken: "claudeOauthToken",
  OpenRouterKey: "openRouterKey",
} as const;
export type HelmConversionInferenceKeyKind =
  (typeof HelmConversionInferenceKeyKind)[keyof typeof HelmConversionInferenceKeyKind];

/** Converts `HelmConversionInferenceKeyKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const HelmConversionInferenceKeyKindSerializer = {
  parse(json: any, path = "$"): HelmConversionInferenceKeyKind {
    return decodeString(json, path) as HelmConversionInferenceKeyKind;
  },

  serialize(value: HelmConversionInferenceKeyKind | (string & {})): any {
    return value;
  },
};
