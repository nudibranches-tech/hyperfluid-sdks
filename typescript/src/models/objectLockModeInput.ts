// this file is @generated
import { decodeString } from "../decode.js";
/** The two retention modes. */
export const ObjectLockModeInput = {
  Governance: "governance",
  Compliance: "compliance",
} as const;
export type ObjectLockModeInput =
  (typeof ObjectLockModeInput)[keyof typeof ObjectLockModeInput];

/** Converts `ObjectLockModeInput` values from (`parse`) and to (`serialize`) their JSON form. */
export const ObjectLockModeInputSerializer = {
  parse(json: any, path = "$"): ObjectLockModeInput {
    return decodeString(json, path) as ObjectLockModeInput;
  },

  serialize(value: ObjectLockModeInput | (string & {})): any {
    return value;
  },
};
