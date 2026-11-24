// this file is @generated
import { decodeString } from "../decode.js";
/** How the volume comes back. */
export const VolumeRestoreMode = {
  InPlace: "InPlace",
  NewClaim: "NewClaim",
} as const;
export type VolumeRestoreMode =
  (typeof VolumeRestoreMode)[keyof typeof VolumeRestoreMode];

/** Converts `VolumeRestoreMode` values from (`parse`) and to (`serialize`) their JSON form. */
export const VolumeRestoreModeSerializer = {
  parse(json: any, path = "$"): VolumeRestoreMode {
    return decodeString(json, path) as VolumeRestoreMode;
  },

  serialize(value: VolumeRestoreMode | (string & {})): any {
    return value;
  },
};
