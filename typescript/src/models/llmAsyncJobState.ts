// this file is @generated
import { decodeString } from "../decode.js";
/** State of a job (section 4). */
export const LlmAsyncJobState = {
  Validating: "validating",
  Queued: "queued",
  InProgress: "in_progress",
  Finalizing: "finalizing",
  Completed: "completed",
  Failed: "failed",
  Cancelling: "cancelling",
  Cancelled: "cancelled",
  Expired: "expired",
} as const;
export type LlmAsyncJobState = (typeof LlmAsyncJobState)[keyof typeof LlmAsyncJobState];

/** Converts `LlmAsyncJobState` values from (`parse`) and to (`serialize`) their JSON form. */
export const LlmAsyncJobStateSerializer = {
  parse(json: any, path = "$"): LlmAsyncJobState {
    return decodeString(json, path) as LlmAsyncJobState;
  },

  serialize(value: LlmAsyncJobState | (string & {})): any {
    return value;
  },
};
