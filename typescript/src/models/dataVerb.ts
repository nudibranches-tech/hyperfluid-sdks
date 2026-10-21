// this file is @generated
import { decodeString } from "../decode.js";
/** A table verb; declaration order is the order verb lists are emitted in. */
export const DataVerb = {
  Describe: "describe",
  Select: "select",
  Insert: "insert",
  Update: "update",
  Delete: "delete",
  Annotate: "annotate",
  Alter: "alter",
  Create: "create",
  Drop: "drop",
} as const;
export type DataVerb = (typeof DataVerb)[keyof typeof DataVerb] | (string & {});

/** Converts `DataVerb` values from (`parse`) and to (`serialize`) their JSON form. */
export const DataVerbSerializer = {
  parse(json: any, path = "$"): DataVerb {
    return decodeString(json, path);
  },

  serialize(value: DataVerb): any {
    return value;
  },
};
