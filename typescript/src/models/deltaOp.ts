// this file is @generated
import { decodeString } from "../decode.js";

export const DeltaOp = {
  Add: "add",
  Modify: "modify",
  Remove: "remove",
} as const;
export type DeltaOp = (typeof DeltaOp)[keyof typeof DeltaOp];

/** Converts `DeltaOp` values from (`parse`) and to (`serialize`) their JSON form. */
export const DeltaOpSerializer = {
  parse(json: any, path = "$"): DeltaOp {
    return decodeString(json, path) as DeltaOp;
  },

  serialize(value: DeltaOp | (string & {})): any {
    return value;
  },
};
