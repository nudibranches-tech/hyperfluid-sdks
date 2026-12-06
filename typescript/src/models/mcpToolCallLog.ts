// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeMap,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type McpToolCallOutcome,
  McpToolCallOutcomeSerializer,
} from "./mcpToolCallOutcome.js";
/** An agent called a tool on the organization's MCP server. */
export interface McpToolCallLog {
  /** The signed-in user's Keycloak subject. */
  actor: string;
  /** The tool's arguments, redacted. */
  arguments: { [key: string]: unknown };
  /** The agent's OAuth client (`hf-mcp`, `hf-mcp-hosted`). */
  client: string;
  /** A short reason when the outcome is not `succeeded`. */
  detail?: string | null | undefined;
  durationMs: number;
  organizationId: string;
  outcome: McpToolCallOutcome | (string & {});
  requestId: string;
  /** `<organization id>/<tool>`. */
  resourceId: string;
  /** The HTTP status the operation answered with, when it was reached. */
  status?: number | null | undefined;
  tool: string;
}

/** Converts `McpToolCallLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const McpToolCallLogSerializer = {
  parse(json: any, path = "$"): McpToolCallLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "actor",
        "arguments",
        "client",
        "detail",
        "duration_ms",
        "organization_id",
        "outcome",
        "request_id",
        "resource_id",
        "status",
        "tool",
      ]),
      actor: decodeString(json["actor"], path, "actor"),
      arguments: decodeMap(json["arguments"], path, "arguments", (entry: any) => entry),
      client: decodeString(json["client"], path, "client"),
      detail:
        json["detail"] != null
          ? decodeString(json["detail"], path, "detail")
          : json["detail"],
      durationMs: decodeInteger(json["duration_ms"], path, "duration_ms"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      outcome: McpToolCallOutcomeSerializer.parse(
        json["outcome"],
        decodePath(path, "outcome")
      ),
      requestId: decodeString(json["request_id"], path, "request_id"),
      resourceId: decodeString(json["resource_id"], path, "resource_id"),
      status:
        json["status"] != null
          ? decodeInteger(json["status"], path, "status")
          : json["status"],
      tool: decodeString(json["tool"], path, "tool"),
    };
  },

  serialize(value: McpToolCallLog): any {
    return {
      ...extraProperties(value, [
        "actor",
        "arguments",
        "client",
        "detail",
        "durationMs",
        "organizationId",
        "outcome",
        "requestId",
        "resourceId",
        "status",
        "tool",
      ]),
      actor: value.actor,
      arguments: value.arguments,
      client: value.client,
      detail: value.detail,
      duration_ms: value.durationMs,
      organization_id: value.organizationId,
      outcome: McpToolCallOutcomeSerializer.serialize(value.outcome),
      request_id: value.requestId,
      resource_id: value.resourceId,
      status: value.status,
      tool: value.tool,
    };
  },
};
