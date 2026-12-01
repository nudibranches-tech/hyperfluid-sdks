// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type CodeCommandKind, CodeCommandKindSerializer } from "./codeCommandKind.js";

export interface CodeSlashCommand {
  description?: string | undefined;
  kind: CodeCommandKind | (string & {});
  name: string;
  /** Where opencode found it: `command`, `mcp` or `skill`. */
  source: string;
}

/** Converts `CodeSlashCommand` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeSlashCommandSerializer = {
  parse(json: any, path = "$"): CodeSlashCommand {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["description", "kind", "name", "source"]),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : undefined,
      kind: CodeCommandKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      name: decodeString(json["name"], path, "name"),
      source: decodeString(json["source"], path, "source"),
    };
  },

  serialize(value: CodeSlashCommand): any {
    return {
      ...extraProperties(value, ["description", "kind", "name", "source"]),
      description: value.description,
      kind: CodeCommandKindSerializer.serialize(value.kind),
      name: value.name,
      source: value.source,
    };
  },
};
