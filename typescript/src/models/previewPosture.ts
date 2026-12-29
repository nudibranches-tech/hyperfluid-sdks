// this file is @generated
import { decodeString } from "../decode.js";
/** What audit mode does to the workstation preview proxy. */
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
