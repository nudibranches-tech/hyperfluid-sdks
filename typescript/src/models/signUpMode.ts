// this file is @generated
import { decodeString } from "../decode.js";

export const SignUpMode = {
  Open: "Open",
  InviteOnly: "InviteOnly",
  Disabled: "Disabled",
} as const;
export type SignUpMode = (typeof SignUpMode)[keyof typeof SignUpMode];

/** Converts `SignUpMode` values from (`parse`) and to (`serialize`) their JSON form. */
export const SignUpModeSerializer = {
  parse(json: any, path = "$"): SignUpMode {
    return decodeString(json, path) as SignUpMode;
  },

  serialize(value: SignUpMode | (string & {})): any {
    return value;
  },
};
