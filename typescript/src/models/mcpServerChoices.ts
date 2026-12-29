// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type McpLimits, McpLimitsSerializer } from "./mcpLimits.js";
/**
 * What a server offers to the organization's agents. Neither field set means
 * no tool.
 */
export interface McpServerChoices {
  /** Every approved tool, those approved later too. Not together with `tools`. */
  allApprovedTools?: boolean | undefined;
  limits?: McpLimits | null | undefined;
  /** Names of approved tools. */
  tools?: string[] | undefined;
}

/** Converts `McpServerChoices` values from (`parse`) and to (`serialize`) their JSON form. */
export const McpServerChoicesSerializer = {
  parse(json: any, path = "$"): McpServerChoices {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["all_approved_tools", "limits", "tools"]),
      allApprovedTools:
        json["all_approved_tools"] != null
          ? decodeBoolean(json["all_approved_tools"], path, "all_approved_tools")
          : undefined,
      limits:
        json["limits"] != null
          ? McpLimitsSerializer.parse(json["limits"], decodePath(path, "limits"))
          : json["limits"],
      tools:
        json["tools"] != null
          ? decodeList(json["tools"], path, "tools", (item: any, p: string, i: number) =>
              decodeString(item, p, i)
            )
          : undefined,
    };
  },

  serialize(value: McpServerChoices): any {
    return {
      ...extraProperties(value, ["allApprovedTools", "limits", "tools"]),
      all_approved_tools: value.allApprovedTools,
      limits:
        value.limits != null ? McpLimitsSerializer.serialize(value.limits) : value.limits,
      tools: value.tools,
    };
  },
};
