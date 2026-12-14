// this file is @generated
import { decodeString } from "../decode.js";

export const BuildStatus = {
  Queued: "queued",
  Waiting: "waiting",
  Running: "running",
  Succeeded: "succeeded",
  Failed: "failed",
} as const;
export type BuildStatus = (typeof BuildStatus)[keyof typeof BuildStatus];

/** Converts `BuildStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const BuildStatusSerializer = {
  parse(json: any, path = "$"): BuildStatus {
    return decodeString(json, path) as BuildStatus;
  },

  serialize(value: BuildStatus | (string & {})): any {
    return value;
  },
};
