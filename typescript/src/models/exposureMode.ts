// this file is @generated
import { decodeString } from "../decode.js";
/** How a Trino catalog is surfaced through Bifrost and the unified catalog. */
export const ExposureMode = {
  All: "all",
  Selected: "selected",
} as const;
export type ExposureMode = (typeof ExposureMode)[keyof typeof ExposureMode];

/** Converts `ExposureMode` values from (`parse`) and to (`serialize`) their JSON form. */
export const ExposureModeSerializer = {
  parse(json: any, path = "$"): ExposureMode {
    return decodeString(json, path) as ExposureMode;
  },

  serialize(value: ExposureMode | (string & {})): any {
    return value;
  },
};
