// this file is @generated
import { decodeString } from "../decode.js";
/** Where the value in force comes from. */
export const LlmAsyncRetentionSource = {
  BuiltIn: "built_in",
  Platform: "platform",
  Organization: "organization",
} as const;
export type LlmAsyncRetentionSource =
  (typeof LlmAsyncRetentionSource)[keyof typeof LlmAsyncRetentionSource];

/** Converts `LlmAsyncRetentionSource` values from (`parse`) and to (`serialize`) their JSON form. */
export const LlmAsyncRetentionSourceSerializer = {
  parse(json: any, path = "$"): LlmAsyncRetentionSource {
    return decodeString(json, path) as LlmAsyncRetentionSource;
  },

  serialize(value: LlmAsyncRetentionSource | (string & {})): any {
    return value;
  },
};
