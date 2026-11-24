// this file is @generated
import { decodeString } from "../decode.js";

export const CheckMethod = {
  Source: "source",
  Local: "local",
} as const;
export type CheckMethod = (typeof CheckMethod)[keyof typeof CheckMethod];

/** Converts `CheckMethod` values from (`parse`) and to (`serialize`) their JSON form. */
export const CheckMethodSerializer = {
  parse(json: any, path = "$"): CheckMethod {
    return decodeString(json, path) as CheckMethod;
  },

  serialize(value: CheckMethod | (string & {})): any {
    return value;
  },
};
