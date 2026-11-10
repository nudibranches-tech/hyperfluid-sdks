// this file is @generated
import { decodeString } from "../decode.js";
/**
 * A volume mode a StorageClass's driver serves, Kubernetes spelling on the
 * wire.
 */
export const VolumeMode = {
  Filesystem: "Filesystem",
  Block: "Block",
} as const;
export type VolumeMode = (typeof VolumeMode)[keyof typeof VolumeMode];

/** Converts `VolumeMode` values from (`parse`) and to (`serialize`) their JSON form. */
export const VolumeModeSerializer = {
  parse(json: any, path = "$"): VolumeMode {
    return decodeString(json, path) as VolumeMode;
  },

  serialize(value: VolumeMode | (string & {})): any {
    return value;
  },
};
