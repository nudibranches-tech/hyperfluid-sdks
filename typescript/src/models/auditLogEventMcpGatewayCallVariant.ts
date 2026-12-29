// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type McpGatewayCallLog,
  McpGatewayCallLogSerializer,
} from "./mcpGatewayCallLog.js";
/** A call the MCP gateway governed: its intent, its outcome or its refusal. */
export interface AuditLogEventMcpGatewayCallVariant {
  data: McpGatewayCallLog;
  type: "mcp_gateway_call";
}

/** Converts `AuditLogEventMcpGatewayCallVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventMcpGatewayCallVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventMcpGatewayCallVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: McpGatewayCallLogSerializer.parse(json["data"], decodePath(path, "data")),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "mcp_gateway_call")
          : "mcp_gateway_call",
    };
  },

  serialize(value: AuditLogEventMcpGatewayCallVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: McpGatewayCallLogSerializer.serialize(value.data),
      type: value.type ?? "mcp_gateway_call",
    };
  },
};
