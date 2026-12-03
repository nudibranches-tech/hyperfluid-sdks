// this file is @generated
import { decodeString } from "../decode.js";
/** How the signup form asks one of its optional fields. */
export const SignupFieldMode = {
  Required: "required",
  Optional: "optional",
  Hidden: "hidden",
} as const;
export type SignupFieldMode = (typeof SignupFieldMode)[keyof typeof SignupFieldMode];

/** Converts `SignupFieldMode` values from (`parse`) and to (`serialize`) their JSON form. */
export const SignupFieldModeSerializer = {
  parse(json: any, path = "$"): SignupFieldMode {
    return decodeString(json, path) as SignupFieldMode;
  },

  serialize(value: SignupFieldMode | (string & {})): any {
    return value;
  },
};
