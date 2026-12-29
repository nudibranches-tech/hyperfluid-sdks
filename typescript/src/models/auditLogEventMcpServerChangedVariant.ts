// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type McpServerChangedLog,
  McpServerChangedLogSerializer,
} from "./mcpServerChangedLog.js";
/**
 * A member changed a tool server of their organization on the MCP gateway: what
 * it enables, its credential, whether it runs. Written before the change. The actor is the
 * request's `oauth_id`; the catalog itself is changed by `PlatformAdminAction`.
 */
export interface AuditLogEventMcpServerChangedVariant {
  data: McpServerChangedLog;
  type: "mcp_server_changed";
}

/** Converts `AuditLogEventMcpServerChangedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventMcpServerChangedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventMcpServerChangedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: McpServerChangedLogSerializer.parse(json["data"], decodePath(path, "data")),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "mcp_server_changed")
          : "mcp_server_changed",
    };
  },

  serialize(value: AuditLogEventMcpServerChangedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: McpServerChangedLogSerializer.serialize(value.data),
      type: value.type ?? "mcp_server_changed",
    };
  },
};
