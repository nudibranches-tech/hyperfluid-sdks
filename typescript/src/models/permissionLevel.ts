// this file is @generated
import { decodeString } from "../decode.js";
/** Permission level granted to the user on the target database. */
export const PermissionLevel = {
  Viewer: "viewer",
  Editor: "editor",
} as const;
export type PermissionLevel =
  | (typeof PermissionLevel)[keyof typeof PermissionLevel]
  | (string & {});

/** Converts `PermissionLevel` values from (`parse`) and to (`serialize`) their JSON form. */
export const PermissionLevelSerializer = {
  parse(json: any, path = "$"): PermissionLevel {
    return decodeString(json, path);
  },

  serialize(value: PermissionLevel): any {
    return value;
  },
};
