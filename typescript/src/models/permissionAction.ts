// this file is @generated
import { decodeString } from "../decode.js";
/**
 * The standing permission policy for a tool, as opencode evaluates it before
 * each invocation. `ask` prompts the user (surfaced as a `PendingPermission`),
 * `allow` runs silently, `deny` blocks the call outright.
 */
export const PermissionAction = {
  Ask: "ask",
  Allow: "allow",
  Deny: "deny",
} as const;
export type PermissionAction = (typeof PermissionAction)[keyof typeof PermissionAction];

/** Converts `PermissionAction` values from (`parse`) and to (`serialize`) their JSON form. */
export const PermissionActionSerializer = {
  parse(json: any, path = "$"): PermissionAction {
    return decodeString(json, path) as PermissionAction;
  },

  serialize(value: PermissionAction | (string & {})): any {
    return value;
  },
};
