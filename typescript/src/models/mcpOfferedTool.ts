// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type McpToolEffect, McpToolEffectSerializer } from "./mcpToolEffect.js";
/** A tool as its approved definition describes it. */
export interface McpOfferedTool {
  description?: string | null | undefined;
  effect: McpToolEffect | (string & {});
  name: string;
  title?: string | null | undefined;
}

/** Converts `McpOfferedTool` values from (`parse`) and to (`serialize`) their JSON form. */
export const McpOfferedToolSerializer = {
  parse(json: any, path = "$"): McpOfferedTool {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["description", "effect", "name", "title"]),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      effect: McpToolEffectSerializer.parse(json["effect"], decodePath(path, "effect")),
      name: decodeString(json["name"], path, "name"),
      title:
        json["title"] != null
          ? decodeString(json["title"], path, "title")
          : json["title"],
    };
  },

  serialize(value: McpOfferedTool): any {
    return {
      ...extraProperties(value, ["description", "effect", "name", "title"]),
      description: value.description,
      effect: McpToolEffectSerializer.serialize(value.effect),
      name: value.name,
      title: value.title,
    };
  },
};
