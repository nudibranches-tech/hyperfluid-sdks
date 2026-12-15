// this file is @generated
import { decodeString } from "../decode.js";

export const YggRunStatus = {
  Queued: "queued",
  Starting: "starting",
  Running: "running",
  Succeeded: "succeeded",
  Failed: "failed",
  Cancelled: "cancelled",
  TakenOver: "taken_over",
} as const;
export type YggRunStatus = (typeof YggRunStatus)[keyof typeof YggRunStatus];

/** Converts `YggRunStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const YggRunStatusSerializer = {
  parse(json: any, path = "$"): YggRunStatus {
    return decodeString(json, path) as YggRunStatus;
  },

  serialize(value: YggRunStatus | (string & {})): any {
    return value;
  },
};
