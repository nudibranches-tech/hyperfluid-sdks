// this file is @generated
import { decodeString } from "../decode.js";
/**
 * The inference providers a model can come from, as the dev workstation and every other
 * surface that picks a model (a Yggdrasil catalog, ADR-0060 D11) name them on the wire.
 */
export const InferenceProvider = {
  Sapience: "sapience",
  Openrouter: "openrouter",
  Claude: "claude",
} as const;
export type InferenceProvider =
  (typeof InferenceProvider)[keyof typeof InferenceProvider];

/** Converts `InferenceProvider` values from (`parse`) and to (`serialize`) their JSON form. */
export const InferenceProviderSerializer = {
  parse(json: any, path = "$"): InferenceProvider {
    return decodeString(json, path) as InferenceProvider;
  },

  serialize(value: InferenceProvider | (string & {})): any {
    return value;
  },
};
