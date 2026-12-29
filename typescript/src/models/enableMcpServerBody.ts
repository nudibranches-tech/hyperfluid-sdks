// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type McpServerChoices, McpServerChoicesSerializer } from "./mcpServerChoices.js";

export interface EnableMcpServerBody {
  choices?: McpServerChoices | undefined;
  /** The catalog entry. */
  entry: string;
  /**
   * The server's name, for good: it is in its address and in key scopes. The
   * entry's when absent.
   */
  name?: string | null | undefined;
}

/** Converts `EnableMcpServerBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const EnableMcpServerBodySerializer = {
  parse(json: any, path = "$"): EnableMcpServerBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["choices", "entry", "name"]),
      choices:
        json["choices"] != null
          ? McpServerChoicesSerializer.parse(json["choices"], decodePath(path, "choices"))
          : undefined,
      entry: decodeString(json["entry"], path, "entry"),
      name:
        json["name"] != null ? decodeString(json["name"], path, "name") : json["name"],
    };
  },

  serialize(value: EnableMcpServerBody): any {
    return {
      ...extraProperties(value, ["choices", "entry", "name"]),
      choices:
        value.choices != null
          ? McpServerChoicesSerializer.serialize(value.choices)
          : undefined,
      entry: value.entry,
      name: value.name,
    };
  },
};
