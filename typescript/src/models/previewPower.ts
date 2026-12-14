// this file is @generated
import { decodeString } from "../decode.js";
/** Where a Preview stands for the person looking at it. */
export const PreviewPower = {
  Starting: "starting",
  Running: "running",
  Degraded: "degraded",
  Asleep: "asleep",
  Stopped: "stopped",
  Failed: "failed",
  Removed: "removed",
  Unknown: "unknown",
} as const;
export type PreviewPower = (typeof PreviewPower)[keyof typeof PreviewPower];

/** Converts `PreviewPower` values from (`parse`) and to (`serialize`) their JSON form. */
export const PreviewPowerSerializer = {
  parse(json: any, path = "$"): PreviewPower {
    return decodeString(json, path) as PreviewPower;
  },

  serialize(value: PreviewPower | (string & {})): any {
    return value;
  },
};
