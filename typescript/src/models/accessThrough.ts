// this file is @generated
import { decodeString } from "../decode.js";
/** How the principal holds the access. */
export const AccessThrough = {
  OrgRole: "org_role",
  RoleBinding: "role_binding",
  Direct: "direct",
  Group: "group",
} as const;
export type AccessThrough = (typeof AccessThrough)[keyof typeof AccessThrough];

/** Converts `AccessThrough` values from (`parse`) and to (`serialize`) their JSON form. */
export const AccessThroughSerializer = {
  parse(json: any, path = "$"): AccessThrough {
    return decodeString(json, path) as AccessThrough;
  },

  serialize(value: AccessThrough | (string & {})): any {
    return value;
  },
};
