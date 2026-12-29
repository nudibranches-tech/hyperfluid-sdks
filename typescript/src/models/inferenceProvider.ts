// this file is @generated
import { decodeString } from "../decode.js";
/** The inference providers a model can come from. */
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
