// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Where a run's model comes from: an OpenRouter key, sent as a bearer token
 * by the key proxy, or a model the organization serves on Hyperfluid, reached
 * through its LLM gateway with a key minted for the run. The kind is
 * declared, never sniffed from the value.
 *
 * The two Anthropic kinds served the retired `claudeCode` engine. Like it,
 * they are read and never written: settings naming one are refused, and a
 * CR or a row an earlier release stored still parses.
 */
export const HelmConversionInferenceKeyKind = {
  OpenRouterKey: "openRouterKey",
  HyperfluidModel: "hyperfluidModel",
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
