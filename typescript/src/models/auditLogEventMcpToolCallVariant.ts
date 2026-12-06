// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type McpToolCallLog, McpToolCallLogSerializer } from "./mcpToolCallLog.js";
/** An agent called a tool on the organization's MCP server (ADR-0086). */
export interface AuditLogEventMcpToolCallVariant {
  data: McpToolCallLog;
  type: "mcp_tool_call";
}

/** Converts `AuditLogEventMcpToolCallVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventMcpToolCallVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventMcpToolCallVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: McpToolCallLogSerializer.parse(json["data"], decodePath(path, "data")),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "mcp_tool_call")
          : "mcp_tool_call",
    };
  },

  serialize(value: AuditLogEventMcpToolCallVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: McpToolCallLogSerializer.serialize(value.data),
      type: value.type ?? "mcp_tool_call",
    };
  },
};
