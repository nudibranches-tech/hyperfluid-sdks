// this file is @generated
import { extraProperties } from "../json.js";
/**
 * Carries a previously-generated SQL statement back to the model along with
 * why it didn't validate, so the copilot can fix it instead of starting
 * over. Constructed by the handler (not the frontend) when a first
 * generation fails `TinyQueryService::validate_sql` — there is no
 * user-facing "fix it" trigger yet, unlike the dashboards copilot's repair
 * mode, but the shape mirrors it so one is a small addition later.
 */
export interface SqlCopilotRepairContext {
  error: string;
  sql: string;
}

/** Converts `SqlCopilotRepairContext` values from (`parse`) and to (`serialize`) their JSON form. */
export const SqlCopilotRepairContextSerializer = {
  parse(json: any): SqlCopilotRepairContext {
    return {
      ...extraProperties(json, ["error", "sql"]),
      error: json["error"],
      sql: json["sql"],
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
