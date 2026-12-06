// this file is @generated
import { decodeString } from "../decode.js";
/** How an MCP tool call ended. */
export const McpToolCallOutcome = {
  Succeeded: "succeeded",
  Failed: "failed",
  Refused: "refused",
} as const;
export type McpToolCallOutcome =
  (typeof McpToolCallOutcome)[keyof typeof McpToolCallOutcome];

/** Converts `McpToolCallOutcome` values from (`parse`) and to (`serialize`) their JSON form. */
export const McpToolCallOutcomeSerializer = {
  parse(json: any, path = "$"): McpToolCallOutcome {
    return decodeString(json, path) as McpToolCallOutcome;
  },

  serialize(value: McpToolCallOutcome | (string & {})): any {
    return value;
  },
};
