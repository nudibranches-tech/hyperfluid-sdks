// this file is @generated
import { decodeString } from "../decode.js";
/** What approving would do to one grant slot of the requester. */
export const PlannedEffect = {
  NewGrant: "new_grant",
  ExtendsGrant: "extends_grant",
  MakesPermanent: "makes_permanent",
  AlreadyHeld: "already_held",
  NewRoleBinding: "new_role_binding",
  ExtendsRoleBinding: "extends_role_binding",
  OrgWideRole: "org_wide_role",
  ExtendsWiderGrant: "extends_wider_grant",
  SlotHeldWider: "slot_held_wider",
  RoleChange: "role_change",
} as const;
export type PlannedEffect = (typeof PlannedEffect)[keyof typeof PlannedEffect];

/** Converts `PlannedEffect` values from (`parse`) and to (`serialize`) their JSON form. */
export const PlannedEffectSerializer = {
  parse(json: any, path = "$"): PlannedEffect {
    return decodeString(json, path) as PlannedEffect;
  },

  serialize(value: PlannedEffect | (string & {})): any {
    return value;
  },
};
