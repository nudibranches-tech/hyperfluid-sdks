// this file is @generated
import { decodeString } from "../decode.js";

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
