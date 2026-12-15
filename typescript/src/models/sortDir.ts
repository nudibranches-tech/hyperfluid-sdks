// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Direction of a list's `sort` column, sent as the `dir` query parameter.
 * A list ignores it when no `sort` is given.
 */
export const SortDir = {
  Asc: "asc",
  Desc: "desc",
} as const;
export type SortDir = (typeof SortDir)[keyof typeof SortDir];

/** Converts `SortDir` values from (`parse`) and to (`serialize`) their JSON form. */
export const SortDirSerializer = {
  parse(json: any, path = "$"): SortDir {
    return decodeString(json, path) as SortDir;
  },

  serialize(value: SortDir | (string & {})): any {
    return value;
  },
};
