// this file is @generated
import { decodeString } from "../decode.js";
/** Where the caller's database role stands. */
export const IdentityRoleState = {
  NotEnrolled: "not_enrolled",
  Pending: "pending",
  Ready: "ready",
  Conflict: "conflict",
  Disabled: "disabled",
} as const;
export type IdentityRoleState =
  (typeof IdentityRoleState)[keyof typeof IdentityRoleState];

/** Converts `IdentityRoleState` values from (`parse`) and to (`serialize`) their JSON form. */
export const IdentityRoleStateSerializer = {
  parse(json: any, path = "$"): IdentityRoleState {
    return decodeString(json, path) as IdentityRoleState;
  },

  serialize(value: IdentityRoleState | (string & {})): any {
    return value;
  },
};
