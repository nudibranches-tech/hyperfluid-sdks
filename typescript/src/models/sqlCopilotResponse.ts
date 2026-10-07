// this file is @generated
import { extraProperties } from "../json.js";

export interface SqlCopilotResponse {
  /** Model that produced the SQL. */
  model: string;
  /** Copilot commentary shown alongside the result (assumptions, caveats). */
  notes?: string | null | undefined;
  /**
   * No SELECT-only restriction — unlike the dashboards copilot, Tiny
   * Query is a general SQL IDE (the scheduled-queries feature is built
   * around INSERT/CTAS rollups), and running the result is still a
   * separate, explicit action.
   */
  sql: string;
  /**
   * Leading-keyword classification of `sql` (SELECT/INSERT/CTAS/DDL/
   * DELETE/UPDATE/OTHER, see `detect_statement_type`) — lets the frontend
   * hold the review popover open and flag non-SELECT output instead of
   * silently dropping it into the editor.
   */
  statementType: string;
}

/** Converts `SqlCopilotResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const SqlCopilotResponseSerializer = {
  parse(json: any): SqlCopilotResponse {
    return {
      ...extraProperties(json, ["model", "notes", "sql", "statement_type"]),
      model: json["model"],
      notes: json["notes"],
      sql: json["sql"],
      statementType: json["statement_type"],
    };
  },

  serialize(value: SqlCopilotResponse): any {
    return {
      ...extraProperties(value, ["model", "notes", "sql", "statementType"]),
      model: value.model,
      notes: value.notes,
      sql: value.sql,
      statement_type: value.statementType,
    };
  },
};
