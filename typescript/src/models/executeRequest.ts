// this file is @generated
import { extraProperties } from "../json.js";

export interface ExecuteRequest {
  dataDockId: string;
  limit?: number | null | undefined;
  sql: string;
  timeoutSeconds?: number | null | undefined;
}

/** Converts `ExecuteRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const ExecuteRequestSerializer = {
  parse(json: any): ExecuteRequest {
    return {
      ...extraProperties(json, ["data_dock_id", "limit", "sql", "timeout_seconds"]),
      dataDockId: json["data_dock_id"],
      limit: json["limit"],
      sql: json["sql"],
      timeoutSeconds: json["timeout_seconds"],
    };
  },

  serialize(value: ExecuteRequest): any {
    return {
      ...extraProperties(value, ["dataDockId", "limit", "sql", "timeoutSeconds"]),
      data_dock_id: value.dataDockId,
      limit: value.limit,
      sql: value.sql,
      timeout_seconds: value.timeoutSeconds,
    };
  },
};
