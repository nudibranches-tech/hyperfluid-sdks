// this file is @generated
import { decodeString } from "../decode.js";
/** L4 protocol of a VM port, mapping 1:1 to `ServicePort.protocol`. */
export const VirtualMachinePortProtocol = {
  Tcp: "TCP",
  Udp: "UDP",
} as const;
export type VirtualMachinePortProtocol =
  (typeof VirtualMachinePortProtocol)[keyof typeof VirtualMachinePortProtocol];

/** Converts `VirtualMachinePortProtocol` values from (`parse`) and to (`serialize`) their JSON form. */
export const VirtualMachinePortProtocolSerializer = {
  parse(json: any, path = "$"): VirtualMachinePortProtocol {
    return decodeString(json, path) as VirtualMachinePortProtocol;
  },

  serialize(value: VirtualMachinePortProtocol | (string & {})): any {
    return value;
  },
};
