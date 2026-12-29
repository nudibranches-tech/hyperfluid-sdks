// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath, decodeString } from "../decode.js";
import { type McpToolEffect, McpToolEffectSerializer } from "./mcpToolEffect.js";

export interface McpServerTool {
  approved: boolean;
  /**
   * Enabled, and refused because the organization's `mcp_gateway_write_tools`
   * rule is off.
   */
  blockedByWriteRule: boolean;
  description?: string | null | undefined;
  effect?: (McpToolEffect | (string & {})) | null | undefined;
  enabled: boolean;
  name: string;
  title?: string | null | undefined;
}

/** Converts `McpServerTool` values from (`parse`) and to (`serialize`) their JSON form. */
export const McpServerToolSerializer = {
  parse(json: any, path = "$"): McpServerTool {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "approved",
        "blocked_by_write_rule",
        "description",
        "effect",
        "enabled",
        "name",
        "title",
      ]),
      approved: decodeBoolean(json["approved"], path, "approved"),
      blockedByWriteRule: decodeBoolean(
        json["blocked_by_write_rule"],
        path,
        "blocked_by_write_rule"
      ),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      effect:
        json["effect"] != null
          ? McpToolEffectSerializer.parse(json["effect"], decodePath(path, "effect"))
          : json["effect"],
      enabled: decodeBoolean(json["enabled"], path, "enabled"),
      name: decodeString(json["name"], path, "name"),
      title:
        json["title"] != null
          ? decodeString(json["title"], path, "title")
          : json["title"],
    };
  },

  serialize(value: McpServerTool): any {
    return {
      ...extraProperties(value, [
        "approved",
        "blockedByWriteRule",
        "description",
        "effect",
        "enabled",
        "name",
        "title",
      ]),
      approved: value.approved,
      blocked_by_write_rule: value.blockedByWriteRule,
      description: value.description,
      effect:
        value.effect != null
          ? McpToolEffectSerializer.serialize(value.effect)
          : value.effect,
      enabled: value.enabled,
      name: value.name,
      title: value.title,
    };
  },
};
