// this file is @generated
import { decodeString } from "../decode.js";
/** What requested a scan. */
export const ScanTrigger = {
  Push: "push",
  Scheduled: "scheduled",
  Manual: "manual",
} as const;
export type ScanTrigger = (typeof ScanTrigger)[keyof typeof ScanTrigger];

/** Converts `ScanTrigger` values from (`parse`) and to (`serialize`) their JSON form. */
export const ScanTriggerSerializer = {
  parse(json: any, path = "$"): ScanTrigger {
    return decodeString(json, path) as ScanTrigger;
  },

  serialize(value: ScanTrigger | (string & {})): any {
    return value;
  },
};
