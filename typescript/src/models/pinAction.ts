// this file is @generated
import { decodeString } from "../decode.js";
/** What a pin did to an environment: put a release on it, or Return it to an earlier one. */
export const PinAction = {
  Put: "put",
  Return: "return",
} as const;
export type PinAction = (typeof PinAction)[keyof typeof PinAction];

/** Converts `PinAction` values from (`parse`) and to (`serialize`) their JSON form. */
export const PinActionSerializer = {
  parse(json: any, path = "$"): PinAction {
    return decodeString(json, path) as PinAction;
  },

  serialize(value: PinAction | (string & {})): any {
    return value;
  },
};
