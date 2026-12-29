// this file is @generated
import { decodeString } from "../decode.js";

export const EgressProtocolDto = {
  Tcp: "TCP",
  Udp: "UDP",
} as const;
export type EgressProtocolDto =
  (typeof EgressProtocolDto)[keyof typeof EgressProtocolDto];

/** Converts `EgressProtocolDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const EgressProtocolDtoSerializer = {
  parse(json: any, path = "$"): EgressProtocolDto {
    return decodeString(json, path) as EgressProtocolDto;
  },

  serialize(value: EgressProtocolDto | (string & {})): any {
    return value;
  },
};
