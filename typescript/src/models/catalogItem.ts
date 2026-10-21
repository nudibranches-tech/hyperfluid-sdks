// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * A pre-baked agent the user can pick from the dropdown. The catalog is the
 * built-in defaults below MERGED with any `Agent` custom resources an org has
 * applied; the frontend renders one option per entry and keys the workspace
 * layout off `layout`.
 */
export interface CatalogItem {
  defaultSystemPrompt: string;
  description: string;
  id: string;
  /**
   * Workspace layout the console renders for this agent's sessions:
   * `code` | `cve` | `redteam` | `review` | `test`. Unknown values fall
   * back to the conversational `code` layout on the frontend.
   */
  layout: string;
  name: string;
  /**
   * Optional one-click scan prompt the dashboard layouts send. `None` for
   * the built-ins (they use their own baked-in prompt).
   */
  scanPrompt?: string | null | undefined;
}

/** Converts `CatalogItem` values from (`parse`) and to (`serialize`) their JSON form. */
export const CatalogItemSerializer = {
  parse(json: any, path = "$"): CatalogItem {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "default_system_prompt",
        "description",
        "id",
        "layout",
        "name",
        "scan_prompt",
      ]),
      defaultSystemPrompt: decodeString(
        json["default_system_prompt"],
        path,
        "default_system_prompt"
      ),
      description: decodeString(json["description"], path, "description"),
      id: decodeString(json["id"], path, "id"),
      layout: decodeString(json["layout"], path, "layout"),
      name: decodeString(json["name"], path, "name"),
      scanPrompt:
        json["scan_prompt"] != null
          ? decodeString(json["scan_prompt"], path, "scan_prompt")
          : json["scan_prompt"],
    };
  },

  serialize(value: CatalogItem): any {
    return {
      ...extraProperties(value, [
        "defaultSystemPrompt",
        "description",
        "id",
        "layout",
        "name",
        "scanPrompt",
      ]),
      default_system_prompt: value.defaultSystemPrompt,
      description: value.description,
      id: value.id,
      layout: value.layout,
      name: value.name,
      scan_prompt: value.scanPrompt,
    };
  },
};
