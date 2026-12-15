// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Sortable columns of the changes of access made outside a request. No `sort`
 * keeps the default order, newest first.
 */
export const DirectAccessChangeSort = {
  CreatedAt: "created_at",
  ScopePath: "scope_path",
  Acknowledged: "acknowledged",
} as const;
export type DirectAccessChangeSort =
  (typeof DirectAccessChangeSort)[keyof typeof DirectAccessChangeSort];

/** Converts `DirectAccessChangeSort` values from (`parse`) and to (`serialize`) their JSON form. */
export const DirectAccessChangeSortSerializer = {
  parse(json: any, path = "$"): DirectAccessChangeSort {
    return decodeString(json, path) as DirectAccessChangeSort;
  },

  serialize(value: DirectAccessChangeSort | (string & {})): any {
    return value;
  },
};
