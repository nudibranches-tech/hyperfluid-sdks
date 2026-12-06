// this file is @generated
import { decodeString } from "../decode.js";
/** The closed tool set. The two terminal tools end a turn. */
export const ToolName = {
  SearchLogs: "search_logs",
  GetMetrics: "get_metrics",
  GetAppStatus: "get_app_status",
  ListDeploys: "list_deploys",
  GetDatabaseStatus: "get_database_status",
  MapEnvironment: "map_environment",
  SubmitFindings: "submit_findings",
  SubmitInconclusive: "submit_inconclusive",
} as const;
export type ToolName = (typeof ToolName)[keyof typeof ToolName];

/** Converts `ToolName` values from (`parse`) and to (`serialize`) their JSON form. */
export const ToolNameSerializer = {
  parse(json: any, path = "$"): ToolName {
    return decodeString(json, path) as ToolName;
  },

  serialize(value: ToolName | (string & {})): any {
    return value;
  },
};
