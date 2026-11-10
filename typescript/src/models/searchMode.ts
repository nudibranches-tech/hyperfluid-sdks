// this file is @generated
import { decodeString } from "../decode.js";
/**
 * How to interpret the free-text `search` term (logs explorer).
 *
 * - `Text` (default): a case-insensitive SUBSTRING match. The term is
 *   RE2-escaped so every metacharacter is literal — `health` matches
 *   `GET /healthz`, `a.b` matches only a literal `a.b`.
 * - `Regex`: the term is a user-authored RE2 pattern, validated to compile
 *   before it is embedded. Still forced case-insensitive (a power user can
 *   override with an inline `(?-i)`).
 *
 * Both modes render to the same `~"(?i)…"` LogsQL regex filter on `_msg`; the
 * only difference is whether the term is escaped (Text) or passed through
 * (Regex). The term is always wrapped in a length-capped, quote/backslash
 * escaped LogsQL string — never raw query syntax.
 */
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
