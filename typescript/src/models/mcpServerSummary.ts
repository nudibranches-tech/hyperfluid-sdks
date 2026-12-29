// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type McpServerState, McpServerStateSerializer } from "./mcpServerState.js";

export interface McpServerSummary {
  displayName: string;
  entry: string;
  missingCertifications: string[];
  name: string;
  publisher?: string | null | undefined;
  /** The platform's word for `state`. */
  reason: string;
  state: McpServerState | (string & {});
  toolsApproved: number;
  toolsEnabled: number;
  writeToolsEnabled: number;
}

/** Converts `McpServerSummary` values from (`parse`) and to (`serialize`) their JSON form. */
export const McpServerSummarySerializer = {
  parse(json: any, path = "$"): McpServerSummary {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "display_name",
        "entry",
        "missing_certifications",
        "name",
        "publisher",
        "reason",
        "state",
        "tools_approved",
        "tools_enabled",
        "write_tools_enabled",
      ]),
      displayName: decodeString(json["display_name"], path, "display_name"),
      entry: decodeString(json["entry"], path, "entry"),
      missingCertifications: decodeList(
        json["missing_certifications"],
        path,
        "missing_certifications",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      name: decodeString(json["name"], path, "name"),
      publisher:
        json["publisher"] != null
          ? decodeString(json["publisher"], path, "publisher")
          : json["publisher"],
      reason: decodeString(json["reason"], path, "reason"),
      state: McpServerStateSerializer.parse(json["state"], decodePath(path, "state")),
      toolsApproved: decodeInteger(json["tools_approved"], path, "tools_approved"),
      toolsEnabled: decodeInteger(json["tools_enabled"], path, "tools_enabled"),
      writeToolsEnabled: decodeInteger(
        json["write_tools_enabled"],
        path,
        "write_tools_enabled"
      ),
    };
  },

  serialize(value: McpServerSummary): any {
    return {
      ...extraProperties(value, [
        "displayName",
        "entry",
        "missingCertifications",
        "name",
        "publisher",
        "reason",
        "state",
        "toolsApproved",
        "toolsEnabled",
        "writeToolsEnabled",
      ]),
      display_name: value.displayName,
      entry: value.entry,
      missing_certifications: value.missingCertifications,
      name: value.name,
      publisher: value.publisher,
      reason: value.reason,
      state: McpServerStateSerializer.serialize(value.state),
      tools_approved: value.toolsApproved,
      tools_enabled: value.toolsEnabled,
      write_tools_enabled: value.writeToolsEnabled,
    };
  },
};
