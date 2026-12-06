// this file is @generated
import { decodeString } from "../decode.js";
/**
 * The three built-in role bundles. They are seeded as ordinary editable rows in
 * `roles` (`is_system = true`); the ranking here is used **only** to compute the
 * *initial* bundle contents at seed time (a higher tier inherits everything the
 * tiers below it get by default). Enforcement never compares these literals.
 */
export const SystemRole = {
  Viewer: "viewer",
  Editor: "editor",
  Owner: "owner",
} as const;
export type SystemRole = (typeof SystemRole)[keyof typeof SystemRole];

/** Converts `SystemRole` values from (`parse`) and to (`serialize`) their JSON form. */
export const SystemRoleSerializer = {
  parse(json: any, path = "$"): SystemRole {
    return decodeString(json, path) as SystemRole;
  },

  serialize(value: SystemRole | (string & {})): any {
    return value;
  },
};
