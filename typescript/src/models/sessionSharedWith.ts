// this file is @generated
import { decodeString } from "../decode.js";

export const SessionSharedWith = {
  Browser: "browser",
  App: "app",
} as const;
export type SessionSharedWith =
  (typeof SessionSharedWith)[keyof typeof SessionSharedWith];

/** Converts `SessionSharedWith` values from (`parse`) and to (`serialize`) their JSON form. */
export const SessionSharedWithSerializer = {
  parse(json: any, path = "$"): SessionSharedWith {
    return decodeString(json, path) as SessionSharedWith;
  },

  serialize(value: SessionSharedWith | (string & {})): any {
    return value;
  },
};
