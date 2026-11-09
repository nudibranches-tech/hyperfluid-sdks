// this file is @generated
import { decodeString } from "../decode.js";
/** How a VM uses an image. */
export const VmImageKind = {
  Disk: "disk",
  Installer: "installer",
} as const;
export type VmImageKind = (typeof VmImageKind)[keyof typeof VmImageKind];

/** Converts `VmImageKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const VmImageKindSerializer = {
  parse(json: any, path = "$"): VmImageKind {
    return decodeString(json, path) as VmImageKind;
  },

  serialize(value: VmImageKind | (string & {})): any {
    return value;
  },
};
