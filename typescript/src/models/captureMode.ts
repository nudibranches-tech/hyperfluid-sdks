// this file is @generated
import { decodeString } from "../decode.js";
/** What a capture renders: the Screens of the Spec, or the pages a crawl from `/` finds. */
export const CaptureMode = {
  Screens: "screens",
  Discover: "discover",
} as const;
export type CaptureMode = (typeof CaptureMode)[keyof typeof CaptureMode];

/** Converts `CaptureMode` values from (`parse`) and to (`serialize`) their JSON form. */
export const CaptureModeSerializer = {
  parse(json: any, path = "$"): CaptureMode {
    return decodeString(json, path) as CaptureMode;
  },

  serialize(value: CaptureMode | (string & {})): any {
    return value;
  },
};
