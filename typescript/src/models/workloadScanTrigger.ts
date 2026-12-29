// this file is @generated
import { decodeString } from "../decode.js";
/** What triggered a scan. */
export const WorkloadScanTrigger = {
  FirstSight: "first_sight",
  Scheduled: "scheduled",
  Manual: "manual",
  DbUpdate: "db_update",
} as const;
export type WorkloadScanTrigger =
  (typeof WorkloadScanTrigger)[keyof typeof WorkloadScanTrigger];

/** Converts `WorkloadScanTrigger` values from (`parse`) and to (`serialize`) their JSON form. */
export const WorkloadScanTriggerSerializer = {
  parse(json: any, path = "$"): WorkloadScanTrigger {
    return decodeString(json, path) as WorkloadScanTrigger;
  },

  serialize(value: WorkloadScanTrigger | (string & {})): any {
    return value;
  },
};
