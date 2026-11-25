// this file is @generated
import { decodeString } from "../decode.js";

export const NetworkDirection = {
  Ingress: "ingress",
  Egress: "egress",
  Internal: "internal",
} as const;
export type NetworkDirection = (typeof NetworkDirection)[keyof typeof NetworkDirection];

/** Converts `NetworkDirection` values from (`parse`) and to (`serialize`) their JSON form. */
export const NetworkDirectionSerializer = {
  parse(json: any, path = "$"): NetworkDirection {
    return decodeString(json, path) as NetworkDirection;
  },

  serialize(value: NetworkDirection | (string & {})): any {
    return value;
  },
};
