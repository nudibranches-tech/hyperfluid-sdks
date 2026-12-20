// this file is @generated
import { decodeString } from "../decode.js";
/** `batch` for an upload, `batch_output` for a batch's output and error files. */
export const LlmAsyncFilePurpose = {
  Batch: "batch",
  BatchOutput: "batch_output",
} as const;
export type LlmAsyncFilePurpose =
  (typeof LlmAsyncFilePurpose)[keyof typeof LlmAsyncFilePurpose];

/** Converts `LlmAsyncFilePurpose` values from (`parse`) and to (`serialize`) their JSON form. */
export const LlmAsyncFilePurposeSerializer = {
  parse(json: any, path = "$"): LlmAsyncFilePurpose {
    return decodeString(json, path) as LlmAsyncFilePurpose;
  },

  serialize(value: LlmAsyncFilePurpose | (string & {})): any {
    return value;
  },
};
