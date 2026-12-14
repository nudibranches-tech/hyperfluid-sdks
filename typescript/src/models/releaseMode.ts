// this file is @generated
import { decodeString } from "../decode.js";
/** How releases are cut for a product (ADR-0060 D13.5). */
export const ReleaseMode = {
  Continuous: "continuous",
  Train: "train",
} as const;
export type ReleaseMode = (typeof ReleaseMode)[keyof typeof ReleaseMode];

/** Converts `ReleaseMode` values from (`parse`) and to (`serialize`) their JSON form. */
export const ReleaseModeSerializer = {
  parse(json: any, path = "$"): ReleaseMode {
    return decodeString(json, path) as ReleaseMode;
  },

  serialize(value: ReleaseMode | (string & {})): any {
    return value;
  },
};
