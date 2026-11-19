// this file is @generated
import { decodeString } from "../decode.js";
/** Whether a virtual machine's address is published and enforced. */
export const VirtualMachineServiceState = {
  NotRequired: "NotRequired",
  Pending: "Pending",
  Ready: "Ready",
  NameConflict: "NameConflict",
  InvalidName: "InvalidName",
  ApplyFailed: "ApplyFailed",
} as const;
export type VirtualMachineServiceState =
  (typeof VirtualMachineServiceState)[keyof typeof VirtualMachineServiceState];

/** Converts `VirtualMachineServiceState` values from (`parse`) and to (`serialize`) their JSON form. */
export const VirtualMachineServiceStateSerializer = {
  parse(json: any, path = "$"): VirtualMachineServiceState {
    return decodeString(json, path) as VirtualMachineServiceState;
  },

  serialize(value: VirtualMachineServiceState | (string & {})): any {
    return value;
  },
};
