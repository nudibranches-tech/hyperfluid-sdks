// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Which parts of a logs answer the caller wants computed (ADR-0064 §4.1).
 *
 * `all` (default) is the historical behaviour: entries, sources and
 * histogram in one answer. `entries` sends one query, `facets` sends the two
 * facet queries and never the entries query.
 */
export const LogsInclude = {
  All: "all",
  Entries: "entries",
  Facets: "facets",
} as const;
export type LogsInclude = (typeof LogsInclude)[keyof typeof LogsInclude];

/** Converts `LogsInclude` values from (`parse`) and to (`serialize`) their JSON form. */
export const LogsIncludeSerializer = {
  parse(json: any, path = "$"): LogsInclude {
    return decodeString(json, path) as LogsInclude;
  },

  serialize(value: LogsInclude | (string & {})): any {
    return value;
  },
};
