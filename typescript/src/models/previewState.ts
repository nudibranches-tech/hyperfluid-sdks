// this file is @generated
import { decodeString } from "../decode.js";

export const PreviewState = {
  Deploying: "deploying",
  Ready: "ready",
  Failed: "failed",
  Stopped: "stopped",
  Removed: "removed",
} as const;
export type PreviewState = (typeof PreviewState)[keyof typeof PreviewState];

/** Converts `PreviewState` values from (`parse`) and to (`serialize`) their JSON form. */
export const PreviewStateSerializer = {
  parse(json: any, path = "$"): PreviewState {
    return decodeString(json, path) as PreviewState;
  },

  serialize(value: PreviewState | (string & {})): any {
    return value;
  },
};
