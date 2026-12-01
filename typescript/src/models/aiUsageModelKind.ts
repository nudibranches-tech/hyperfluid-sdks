// this file is @generated
import { decodeString } from "../decode.js";
/** Which catalog a model name belongs to. */
export const AiUsageModelKind = {
  Shared: "shared",
  Organization: "organization",
  External: "external",
  Unknown: "unknown",
} as const;
export type AiUsageModelKind = (typeof AiUsageModelKind)[keyof typeof AiUsageModelKind];

/** Converts `AiUsageModelKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiUsageModelKindSerializer = {
  parse(json: any, path = "$"): AiUsageModelKind {
    return decodeString(json, path) as AiUsageModelKind;
  },

  serialize(value: AiUsageModelKind | (string & {})): any {
    return value;
  },
};
