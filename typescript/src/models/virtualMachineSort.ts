// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Sortable columns of an environment's virtual machine list. A closed
 * vocabulary: the repository maps each variant to a fixed `ORDER BY`
 * fragment, so caller input never reaches the SQL.
 */
export const VirtualMachineSort = {
  Name: "name",
  Phase: "phase",
  Cpu: "cpu",
  Memory: "memory",
  ImageKey: "image_key",
  IpAddress: "ip_address",
  CreatedAt: "created_at",
} as const;
export type VirtualMachineSort =
  (typeof VirtualMachineSort)[keyof typeof VirtualMachineSort];

/** Converts `VirtualMachineSort` values from (`parse`) and to (`serialize`) their JSON form. */
export const VirtualMachineSortSerializer = {
  parse(json: any, path = "$"): VirtualMachineSort {
    return decodeString(json, path) as VirtualMachineSort;
  },

  serialize(value: VirtualMachineSort | (string & {})): any {
    return value;
  },
};
