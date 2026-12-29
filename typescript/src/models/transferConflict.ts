// this file is @generated
import { decodeString } from "../decode.js";
/** What to do with an object that already exists at the destination. */
export const TransferConflict = {
  Fail: "fail",
  Skip: "skip",
  Overwrite: "overwrite",
} as const;
export type TransferConflict = (typeof TransferConflict)[keyof typeof TransferConflict];

/** Converts `TransferConflict` values from (`parse`) and to (`serialize`) their JSON form. */
export const TransferConflictSerializer = {
  parse(json: any, path = "$"): TransferConflict {
    return decodeString(json, path) as TransferConflict;
  },

  serialize(value: TransferConflict | (string & {})): any {
    return value;
  },
};
