// this file is @generated
import { decodeString } from "../decode.js";
/**
 * An access mode a StorageClass's driver serves, Kubernetes spelling on the
 * wire.
 */
export const VolumeAccessMode = {
  ReadWriteOnce: "ReadWriteOnce",
  ReadWriteOncePod: "ReadWriteOncePod",
  ReadWriteMany: "ReadWriteMany",
  ReadOnlyMany: "ReadOnlyMany",
} as const;
export type VolumeAccessMode = (typeof VolumeAccessMode)[keyof typeof VolumeAccessMode];

/** Converts `VolumeAccessMode` values from (`parse`) and to (`serialize`) their JSON form. */
export const VolumeAccessModeSerializer = {
  parse(json: any, path = "$"): VolumeAccessMode {
    return decodeString(json, path) as VolumeAccessMode;
  },

  serialize(value: VolumeAccessMode | (string & {})): any {
    return value;
  },
};
