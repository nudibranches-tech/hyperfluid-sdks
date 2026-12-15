// this file is @generated
import { decodeString } from "../decode.js";
/** The host's video encoder. */
export const BluewarpCodecState = {
  Available: "available",
  Unavailable: "unavailable",
  Loading: "loading",
} as const;
export type BluewarpCodecState =
  (typeof BluewarpCodecState)[keyof typeof BluewarpCodecState];

/** Converts `BluewarpCodecState` values from (`parse`) and to (`serialize`) their JSON form. */
export const BluewarpCodecStateSerializer = {
  parse(json: any, path = "$"): BluewarpCodecState {
    return decodeString(json, path) as BluewarpCodecState;
  },

  serialize(value: BluewarpCodecState | (string & {})): any {
    return value;
  },
};
