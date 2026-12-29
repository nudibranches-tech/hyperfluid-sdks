// this file is @generated
import { decodeString } from "../decode.js";
/** How a filter compares a column to its value. */
export const DataDockSearchFilterOperator = {
  Contains: "contains",
  Equals: "equals",
} as const;
export type DataDockSearchFilterOperator =
  (typeof DataDockSearchFilterOperator)[keyof typeof DataDockSearchFilterOperator];

/** Converts `DataDockSearchFilterOperator` values from (`parse`) and to (`serialize`) their JSON form. */
export const DataDockSearchFilterOperatorSerializer = {
  parse(json: any, path = "$"): DataDockSearchFilterOperator {
    return decodeString(json, path) as DataDockSearchFilterOperator;
  },

  serialize(value: DataDockSearchFilterOperator | (string & {})): any {
    return value;
  },
};
