// this file is @generated
import { decodeString } from "../decode.js";
/** The owner's desktop session unit in the guest. */
export const BluewarpSessionState = {
  Running: "running",
  Starting: "starting",
  Failed: "failed",
} as const;
export type BluewarpSessionState =
  (typeof BluewarpSessionState)[keyof typeof BluewarpSessionState];

/** Converts `BluewarpSessionState` values from (`parse`) and to (`serialize`) their JSON form. */
export const BluewarpSessionStateSerializer = {
  parse(json: any, path = "$"): BluewarpSessionState {
    return decodeString(json, path) as BluewarpSessionState;
  },

  serialize(value: BluewarpSessionState | (string & {})): any {
    return value;
  },
};
