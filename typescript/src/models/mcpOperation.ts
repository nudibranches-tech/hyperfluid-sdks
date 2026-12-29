// this file is @generated
import { decodeString } from "../decode.js";
/** The MCP operation. */
export const McpOperation = {
  McpCall: "mcp.call",
  McpList: "mcp.list",
} as const;
export type McpOperation = (typeof McpOperation)[keyof typeof McpOperation];

/** Converts `McpOperation` values from (`parse`) and to (`serialize`) their JSON form. */
export const McpOperationSerializer = {
  parse(json: any, path = "$"): McpOperation {
    return decodeString(json, path) as McpOperation;
  },

  serialize(value: McpOperation | (string & {})): any {
    return value;
  },
};
