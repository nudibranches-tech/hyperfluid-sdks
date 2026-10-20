// this file is @generated
import { decodeString } from "../decode.js";
/** Table verbs every authenticated principal holds on a data dock without a grant. Only `all` is accepted on update; unset means `all`. */
export const DataAccessBaseline = {
  None: "none",
  Describe: "describe",
  Select: "select",
  All: "all",
} as const;
export type DataAccessBaseline =
  | (typeof DataAccessBaseline)[keyof typeof DataAccessBaseline]
  | (string & {});

/** Converts `DataAccessBaseline` values from (`parse`) and to (`serialize`) their JSON form. */
export const DataAccessBaselineSerializer = {
  parse(json: any, path = "$"): DataAccessBaseline {
    return decodeString(json, path);
  },

  serialize(value: DataAccessBaseline): any {
    return value;
  },
};
