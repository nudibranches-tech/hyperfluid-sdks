// this file is @generated
import { decodeString } from "../decode.js";
/** A batch or one async request. */
export const LlmAsyncJobKind = {
  Batch: "batch",
  Request: "request",
} as const;
export type LlmAsyncJobKind = (typeof LlmAsyncJobKind)[keyof typeof LlmAsyncJobKind];

/** Converts `LlmAsyncJobKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const LlmAsyncJobKindSerializer = {
  parse(json: any, path = "$"): LlmAsyncJobKind {
    return decodeString(json, path) as LlmAsyncJobKind;
  },

  serialize(value: LlmAsyncJobKind | (string & {})): any {
    return value;
  },
};
