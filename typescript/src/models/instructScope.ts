// this file is @generated
import { decodeString } from "../decode.js";

export const InstructScope = {
  AddHere: "add_here",
  NewChange: "new_change",
} as const;
export type InstructScope = (typeof InstructScope)[keyof typeof InstructScope];

/** Converts `InstructScope` values from (`parse`) and to (`serialize`) their JSON form. */
export const InstructScopeSerializer = {
  parse(json: any, path = "$"): InstructScope {
    return decodeString(json, path) as InstructScope;
  },

  serialize(value: InstructScope | (string & {})): any {
    return value;
  },
};
