// this file is @generated
import { decodeString } from "../decode.js";
/** What an admin says a tool does. */
export const McpToolEffect = {
  Read: "read",
  Write: "write",
} as const;
export type McpToolEffect = (typeof McpToolEffect)[keyof typeof McpToolEffect];

/** Converts `McpToolEffect` values from (`parse`) and to (`serialize`) their JSON form. */
export const McpToolEffectSerializer = {
  parse(json: any, path = "$"): McpToolEffect {
    return decodeString(json, path) as McpToolEffect;
  },

  serialize(value: McpToolEffect | (string & {})): any {
    return value;
  },
};
