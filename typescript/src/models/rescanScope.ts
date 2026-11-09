// this file is @generated
import { decodeString } from "../decode.js";
/**
 * What an organization-scoped rescan may target. Every scope is bounded by
 * the caller's organization.
 */
export const RescanScope = {
  Digest: "digest",
  Workload: "workload",
  Organization: "organization",
} as const;
export type RescanScope = (typeof RescanScope)[keyof typeof RescanScope];

/** Converts `RescanScope` values from (`parse`) and to (`serialize`) their JSON form. */
export const RescanScopeSerializer = {
  parse(json: any, path = "$"): RescanScope {
    return decodeString(json, path) as RescanScope;
  },

  serialize(value: RescanScope | (string & {})): any {
    return value;
  },
};
