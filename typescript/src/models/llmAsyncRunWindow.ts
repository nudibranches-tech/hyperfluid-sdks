// this file is @generated
import { decodeString } from "../decode.js";
/** When a job's items may run: any time, or only inside the off-peak windows (ADR-0084). */
export const LlmAsyncRunWindow = {
  Any: "any",
  OffPeak: "off_peak",
} as const;
export type LlmAsyncRunWindow =
  (typeof LlmAsyncRunWindow)[keyof typeof LlmAsyncRunWindow];

/** Converts `LlmAsyncRunWindow` values from (`parse`) and to (`serialize`) their JSON form. */
export const LlmAsyncRunWindowSerializer = {
  parse(json: any, path = "$"): LlmAsyncRunWindow {
    return decodeString(json, path) as LlmAsyncRunWindow;
  },

  serialize(value: LlmAsyncRunWindow | (string & {})): any {
    return value;
  },
};
