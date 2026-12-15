// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Sortable columns of a virtual machine's guest user list. A closed
 * vocabulary: the repository maps each variant to a fixed `ORDER BY`
 * fragment, so caller input never reaches the SQL.
 */
export const VirtualMachineUserSort = {
  Username: "username",
  Phase: "phase",
  HasPassword: "has_password",
  CreatedAt: "created_at",
} as const;
export type VirtualMachineUserSort =
  (typeof VirtualMachineUserSort)[keyof typeof VirtualMachineUserSort];

/** Converts `VirtualMachineUserSort` values from (`parse`) and to (`serialize`) their JSON form. */
export const VirtualMachineUserSortSerializer = {
  parse(json: any, path = "$"): VirtualMachineUserSort {
    return decodeString(json, path) as VirtualMachineUserSort;
  },

  serialize(value: VirtualMachineUserSort | (string & {})): any {
    return value;
  },
};
