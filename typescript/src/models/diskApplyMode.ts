// this file is @generated
import { decodeString } from "../decode.js";
/** When a disk change reaches the guest (ADR-0079 D5). */
export const DiskApplyMode = {
  Restart: "restart",
  Now: "now",
} as const;
export type DiskApplyMode = (typeof DiskApplyMode)[keyof typeof DiskApplyMode];

/** Converts `DiskApplyMode` values from (`parse`) and to (`serialize`) their JSON form. */
export const DiskApplyModeSerializer = {
  parse(json: any, path = "$"): DiskApplyMode {
    return decodeString(json, path) as DiskApplyMode;
  },

  serialize(value: DiskApplyMode | (string & {})): any {
    return value;
  },
};
