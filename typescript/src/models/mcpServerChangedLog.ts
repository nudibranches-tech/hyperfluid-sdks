// this file is @generated
import { extraProperties } from "../json.js";
import { decodeMap, decodeObject, decodePath, decodeString } from "../decode.js";
import { type McpServerAction, McpServerActionSerializer } from "./mcpServerAction.js";
import {
  type McpServerChangeOutcome,
  McpServerChangeOutcomeSerializer,
} from "./mcpServerChangeOutcome.js";
/**
 * Audit payload for a change of one of the organization's tool servers. Never a credential: only
 * that one was set, and for which address.
 */
export interface McpServerChangedLog {
  action: McpServerAction | (string & {});
  attemptId: string;
  /** The catalog entry the server uses. */
  catalogEntry: string;
  /** What changed, field by field. */
  details?: { [key: string]: string } | undefined;
  outcome: McpServerChangeOutcome | (string & {});
  /**
   * The server's name, named `resource_id` so the audit-log API's
   * `event->'data'->>'resource_id'` filter reaches this event.
   */
  resourceId: string;
}

/** Converts `McpServerChangedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const McpServerChangedLogSerializer = {
  parse(json: any, path = "$"): McpServerChangedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "action",
        "attempt_id",
        "catalog_entry",
        "details",
        "outcome",
        "resource_id",
      ]),
      action: McpServerActionSerializer.parse(json["action"], decodePath(path, "action")),
      attemptId: decodeString(json["attempt_id"], path, "attempt_id"),
      catalogEntry: decodeString(json["catalog_entry"], path, "catalog_entry"),
      details:
        json["details"] != null
          ? decodeMap(
              json["details"],
              path,
              "details",
              (entry: any, p: string, key: string) => decodeString(entry, p, key)
            )
          : undefined,
      outcome: McpServerChangeOutcomeSerializer.parse(
        json["outcome"],
        decodePath(path, "outcome")
      ),
      resourceId: decodeString(json["resource_id"], path, "resource_id"),
    };
  },

  serialize(value: McpServerChangedLog): any {
    return {
      ...extraProperties(value, [
        "action",
        "attemptId",
        "catalogEntry",
        "details",
        "outcome",
        "resourceId",
      ]),
      action: McpServerActionSerializer.serialize(value.action),
      attempt_id: value.attemptId,
      catalog_entry: value.catalogEntry,
      details: value.details,
      outcome: McpServerChangeOutcomeSerializer.serialize(value.outcome),
      resource_id: value.resourceId,
    };
  },
};
