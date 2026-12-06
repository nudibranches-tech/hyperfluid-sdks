// this file is @generated
import { decodeString } from "../decode.js";
/** A question put to the inventory. A line answers it or does not. */
export const InventoryFilter = {
  DirectOutsideGroups: "direct_outside_groups",
  SensitiveHolders: "sensitive_holders",
  EndingIn7Days: "ending_in_7_days",
  ChangedWithoutRequest: "changed_without_request",
  RolesChangedSinceRequest: "roles_changed_since_request",
} as const;
export type InventoryFilter = (typeof InventoryFilter)[keyof typeof InventoryFilter];

/** Converts `InventoryFilter` values from (`parse`) and to (`serialize`) their JSON form. */
export const InventoryFilterSerializer = {
  parse(json: any, path = "$"): InventoryFilter {
    return decodeString(json, path) as InventoryFilter;
  },

  serialize(value: InventoryFilter | (string & {})): any {
    return value;
  },
};
