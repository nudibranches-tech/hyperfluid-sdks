// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Outcome of a saved query's most recent scheduled run.
 *
 * Mirrored into the DB column `last_status` (TEXT with a CHECK constraint on
 * the same vocabulary) and into the OpenAPI spec as an `enum`, so every
 * consumer — frontend via hey-api, operator via progenitor, SDK users — sees
 * the same closed set instead of guessing at free-form text.
 */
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
