// this file is @generated
import { decodeString } from "../decode.js";

export const FlowDirection = {
  Ingress: "ingress",
  Egress: "egress",
} as const;
export type FlowDirection =
  | (typeof FlowDirection)[keyof typeof FlowDirection]
  | (string & {});

/** Converts `FlowDirection` values from (`parse`) and to (`serialize`) their JSON form. */
export const FlowDirectionSerializer = {
  parse(json: any, path = "$"): FlowDirection {
    return decodeString(json, path);
  },

  serialize(value: FlowDirection): any {
    return value;
  },
};
