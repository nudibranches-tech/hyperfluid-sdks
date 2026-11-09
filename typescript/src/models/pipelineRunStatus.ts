// this file is @generated
import { decodeString } from "../decode.js";

export const PipelineRunStatus = {
  Pending: "pending",
  Running: "running",
  Completed: "completed",
  Failed: "failed",
} as const;
export type PipelineRunStatus =
  (typeof PipelineRunStatus)[keyof typeof PipelineRunStatus];

/** Converts `PipelineRunStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const PipelineRunStatusSerializer = {
  parse(json: any, path = "$"): PipelineRunStatus {
    return decodeString(json, path) as PipelineRunStatus;
  },

  serialize(value: PipelineRunStatus | (string & {})): any {
    return value;
  },
};
