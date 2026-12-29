// this file is @generated
import { decodeString } from "../decode.js";

export const TransferOperation = {
  Copy: "copy",
  Move: "move",
} as const;
export type TransferOperation =
  (typeof TransferOperation)[keyof typeof TransferOperation];

/** Converts `TransferOperation` values from (`parse`) and to (`serialize`) their JSON form. */
export const TransferOperationSerializer = {
  parse(json: any, path = "$"): TransferOperation {
    return decodeString(json, path) as TransferOperation;
  },

  serialize(value: TransferOperation | (string & {})): any {
    return value;
  },
};
