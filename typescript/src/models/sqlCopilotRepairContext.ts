// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * A SQL statement that failed and why, for the copilot to explain and fix
 * instead of starting over.
 */
export interface SqlCopilotRepairContext {
  /** The engine's error. Only its beginning is given to the model. */
  error: string;
  /** The statement that failed, at most 6000 characters. */
  sql: string;
}

/** Converts `SqlCopilotRepairContext` values from (`parse`) and to (`serialize`) their JSON form. */
export const SqlCopilotRepairContextSerializer = {
  parse(json: any, path = "$"): SqlCopilotRepairContext {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["error", "sql"]),
      error: decodeString(json["error"], path, "error"),
      sql: decodeString(json["sql"], path, "sql"),
    };
  },

  serialize(value: SqlCopilotRepairContext): any {
    return {
      ...extraProperties(value, ["error", "sql"]),
      error: value.error,
      sql: value.sql,
    };
  },
};
