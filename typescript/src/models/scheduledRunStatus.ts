// this file is @generated
import { decodeString } from "../decode.js";
/** Outcome of a saved query's most recent scheduled run. */
export const ScheduledRunStatus = {
  Succeeded: "succeeded",
  Failed: "failed",
} as const;
export type ScheduledRunStatus =
  (typeof ScheduledRunStatus)[keyof typeof ScheduledRunStatus];

/** Converts `ScheduledRunStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const ScheduledRunStatusSerializer = {
  parse(json: any, path = "$"): ScheduledRunStatus {
    return decodeString(json, path) as ScheduledRunStatus;
  },

  serialize(value: ScheduledRunStatus | (string & {})): any {
    return value;
  },
};
