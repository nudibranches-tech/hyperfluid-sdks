// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeList, decodeObject, decodePath } from "../decode.js";
import { type McpOfferedServer, McpOfferedServerSerializer } from "./mcpOfferedServer.js";
import { type McpServerSummary, McpServerSummarySerializer } from "./mcpServerSummary.js";

export interface McpServersView {
  offered: McpOfferedServer[];
  servers: McpServerSummary[];
  writeToolsAllowed: boolean;
}

/** Converts `McpServersView` values from (`parse`) and to (`serialize`) their JSON form. */
export const McpServersViewSerializer = {
  parse(json: any, path = "$"): McpServersView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["offered", "servers", "write_tools_allowed"]),
      offered: decodeList(
        json["offered"],
        path,
        "offered",
        (item: any, p: string, i: number) =>
          McpOfferedServerSerializer.parse(item, decodePath(p, i))
      ),
      servers: decodeList(
        json["servers"],
        path,
        "servers",
        (item: any, p: string, i: number) =>
          McpServerSummarySerializer.parse(item, decodePath(p, i))
      ),
      writeToolsAllowed: decodeBoolean(
        json["write_tools_allowed"],
        path,
        "write_tools_allowed"
      ),
    };
  },

  serialize(value: McpServersView): any {
    return {
      ...extraProperties(value, ["offered", "servers", "writeToolsAllowed"]),
      offered: value.offered.map((item: any) =>
        McpOfferedServerSerializer.serialize(item)
      ),
      servers: value.servers.map((item: any) =>
        McpServerSummarySerializer.serialize(item)
      ),
      write_tools_allowed: value.writeToolsAllowed,
    };
  },
};
