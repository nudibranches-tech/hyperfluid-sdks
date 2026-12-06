// this file is @generated
import { decodeString } from "../decode.js";
/** How a pipeline relates to the platform's off-peak windows (ADR-0084 D17). */
export const OffPeakMode = {
  Only: "only",
} as const;
export type OffPeakMode = (typeof OffPeakMode)[keyof typeof OffPeakMode];

/** Converts `OffPeakMode` values from (`parse`) and to (`serialize`) their JSON form. */
export const OffPeakModeSerializer = {
  parse(json: any, path = "$"): OffPeakMode {
    return decodeString(json, path) as OffPeakMode;
  },

  serialize(value: OffPeakMode | (string & {})): any {
    return value;
  },
};
