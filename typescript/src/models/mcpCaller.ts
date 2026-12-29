// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type McpCallerKind, McpCallerKindSerializer } from "./mcpCallerKind.js";
/** Whose credential made the calls. */
export interface McpCaller {
  /** The key's id, or the subject of the service account. Filter by it with `caller`. */
  id: string;
  kind: McpCallerKind | (string & {});
  /** Absent once the key or the account is gone. */
  name?: string | null | undefined;
  /** The person the key acts for, or who made it. */
  person?: string | null | undefined;
}

/** Converts `McpCaller` values from (`parse`) and to (`serialize`) their JSON form. */
export const McpCallerSerializer = {
  parse(json: any, path = "$"): McpCaller {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["id", "kind", "name", "person"]),
      id: decodeString(json["id"], path, "id"),
      kind: McpCallerKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      name:
        json["name"] != null ? decodeString(json["name"], path, "name") : json["name"],
      person:
        json["person"] != null
          ? decodeString(json["person"], path, "person")
          : json["person"],
    };
  },

  serialize(value: McpCaller): any {
    return {
      ...extraProperties(value, ["id", "kind", "name", "person"]),
      id: value.id,
      kind: McpCallerKindSerializer.serialize(value.kind),
      name: value.name,
      person: value.person,
    };
  },
};
