// this file is @generated
import { decodeString } from "../decode.js";
/** How to interpret the free-text `search` term (logs explorer). */
export const SearchMode = {
  Text: "text",
  Regex: "regex",
} as const;
export type SearchMode = (typeof SearchMode)[keyof typeof SearchMode];

/** Converts `SearchMode` values from (`parse`) and to (`serialize`) their JSON form. */
export const SearchModeSerializer = {
  parse(json: any, path = "$"): SearchMode {
    return decodeString(json, path) as SearchMode;
  },

  serialize(value: SearchMode | (string & {})): any {
    return value;
  },
};
