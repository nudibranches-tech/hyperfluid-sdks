// this file is @generated
import { decodeString } from "../decode.js";

export const EditOp = {
  Add: "add",
  Modify: "modify",
  Remove: "remove",
} as const;
export type EditOp = (typeof EditOp)[keyof typeof EditOp];

/** Converts `EditOp` values from (`parse`) and to (`serialize`) their JSON form. */
export const EditOpSerializer = {
  parse(json: any, path = "$"): EditOp {
    return decodeString(json, path) as EditOp;
  },

  serialize(value: EditOp | (string & {})): any {
    return value;
  },
};
