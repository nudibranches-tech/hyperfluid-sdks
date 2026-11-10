// this file is @generated
import { decodeString } from "../decode.js";
/**
 * What audit mode does to the workstation preview proxy.
 *
 * The preview forwards arbitrary HTTP and WebSocket traffic to any
 * non-reserved port a user listens on, so a `ttyd` on :8080 is a terminal the
 * console tap never sees. An audit mode that ignores that is theatre, so the
 * posture is an explicit, recorded decision rather than an oversight.
 */
export const PreviewPosture = {
  Allow: "allow",
  Record: "record",
  Block: "block",
} as const;
export type PreviewPosture = (typeof PreviewPosture)[keyof typeof PreviewPosture];

/** Converts `PreviewPosture` values from (`parse`) and to (`serialize`) their JSON form. */
export const PreviewPostureSerializer = {
  parse(json: any, path = "$"): PreviewPosture {
    return decodeString(json, path) as PreviewPosture;
  },

  serialize(value: PreviewPosture | (string & {})): any {
    return value;
  },
};
