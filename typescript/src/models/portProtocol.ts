// this file is @generated
import { decodeString } from "../decode.js";
/** L4 protocol of a `ContainerApp` port, mapping 1:1 to `ServicePort.protocol`. */
export const PortProtocol = {
  Tcp: "TCP",
  Udp: "UDP",
  Sctp: "SCTP",
} as const;
export type PortProtocol = (typeof PortProtocol)[keyof typeof PortProtocol];

/** Converts `PortProtocol` values from (`parse`) and to (`serialize`) their JSON form. */
export const PortProtocolSerializer = {
  parse(json: any, path = "$"): PortProtocol {
    return decodeString(json, path) as PortProtocol;
  },

  serialize(value: PortProtocol | (string & {})): any {
    return value;
  },
};
