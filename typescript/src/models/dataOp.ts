// this file is @generated
import { decodeString } from "../decode.js";

export const DataOp = {
  AddEntity: "add_entity",
  AddField: "add_field",
  RemoveField: "remove_field",
  RetypeField: "retype_field",
} as const;
export type DataOp = (typeof DataOp)[keyof typeof DataOp];

/** Converts `DataOp` values from (`parse`) and to (`serialize`) their JSON form. */
export const DataOpSerializer = {
  parse(json: any, path = "$"): DataOp {
    return decodeString(json, path) as DataOp;
  },

  serialize(value: DataOp | (string & {})): any {
    return value;
  },
};
