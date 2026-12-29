// this file is @generated
import { decodeString } from "../decode.js";
/** Permission level granted to the user on the target database. */
export const AirflowConnectionPermissionLevel = {
  Viewer: "viewer",
  Editor: "editor",
} as const;
export type AirflowConnectionPermissionLevel =
  (typeof AirflowConnectionPermissionLevel)[keyof typeof AirflowConnectionPermissionLevel];

/** Converts `AirflowConnectionPermissionLevel` values from (`parse`) and to (`serialize`) their JSON form. */
export const AirflowConnectionPermissionLevelSerializer = {
  parse(json: any, path = "$"): AirflowConnectionPermissionLevel {
    return decodeString(json, path) as AirflowConnectionPermissionLevel;
  },

  serialize(value: AirflowConnectionPermissionLevel | (string & {})): any {
    return value;
  },
};
