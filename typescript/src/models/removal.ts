// this file is @generated
import { decodeString } from "../decode.js";
/**
 * What removing a resource from the Spec does to what the platform made of it, by its kind's
 * decommission semantics: an attached resource is only detached (never deleted, it is the
 * organization's), a key is revoked, anything else is kept, detached, until "Delete data".
 */
export const Removal = {
  Detach: "detach",
  Revoke: "revoke",
  Retain: "retain",
} as const;
export type Removal = (typeof Removal)[keyof typeof Removal];

/** Converts `Removal` values from (`parse`) and to (`serialize`) their JSON form. */
export const RemovalSerializer = {
  parse(json: any, path = "$"): Removal {
    return decodeString(json, path) as Removal;
  },

  serialize(value: Removal | (string & {})): any {
    return value;
  },
};
