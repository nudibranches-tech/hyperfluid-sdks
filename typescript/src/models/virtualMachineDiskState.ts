// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Where one attachment stands. Closed on the wire: the operator's status
 * carries an open state, and a state this console does not know reads as
 * `Waiting` (not settled) rather than failing the decode of the VM.
 */
export const VirtualMachineDiskState = {
  Waiting: "Waiting",
  Refused: "Refused",
  Failed: "Failed",
  PendingStart: "PendingStart",
  Attaching: "Attaching",
  Attached: "Attached",
  PendingRestart: "PendingRestart",
  Detaching: "Detaching",
} as const;
export type VirtualMachineDiskState =
  (typeof VirtualMachineDiskState)[keyof typeof VirtualMachineDiskState];

/** Converts `VirtualMachineDiskState` values from (`parse`) and to (`serialize`) their JSON form. */
export const VirtualMachineDiskStateSerializer = {
  parse(json: any, path = "$"): VirtualMachineDiskState {
    return decodeString(json, path) as VirtualMachineDiskState;
  },

  serialize(value: VirtualMachineDiskState | (string & {})): any {
    return value;
  },
};
