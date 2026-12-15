// this file is @generated
import { decodeString } from "../decode.js";

export const PlanTaskStatus = {
  Todo: "todo",
  Running: "running",
  Done: "done",
  Failed: "failed",
  Cancelled: "cancelled",
} as const;
export type PlanTaskStatus = (typeof PlanTaskStatus)[keyof typeof PlanTaskStatus];

/** Converts `PlanTaskStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const PlanTaskStatusSerializer = {
  parse(json: any, path = "$"): PlanTaskStatus {
    return decodeString(json, path) as PlanTaskStatus;
  },

  serialize(value: PlanTaskStatus | (string & {})): any {
    return value;
  },
};
