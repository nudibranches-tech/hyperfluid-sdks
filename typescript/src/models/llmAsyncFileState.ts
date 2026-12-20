// this file is @generated
import { decodeString } from "../decode.js";
/** State of a file row. */
export const LlmAsyncFileState = {
  Uploading: "uploading",
  Uploaded: "uploaded",
  Deleted: "deleted",
} as const;
export type LlmAsyncFileState =
  (typeof LlmAsyncFileState)[keyof typeof LlmAsyncFileState];

/** Converts `LlmAsyncFileState` values from (`parse`) and to (`serialize`) their JSON form. */
export const LlmAsyncFileStateSerializer = {
  parse(json: any, path = "$"): LlmAsyncFileState {
    return decodeString(json, path) as LlmAsyncFileState;
  },

  serialize(value: LlmAsyncFileState | (string & {})): any {
    return value;
  },
};
