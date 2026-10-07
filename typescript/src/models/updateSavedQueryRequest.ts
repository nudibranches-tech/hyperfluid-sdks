// this file is @generated
import { extraProperties } from "../json.js";

export interface UpdateSavedQueryRequest {
  description?: string | null | undefined;
  /**
   * Absent = keep the current schedule; `null` = unschedule the query;
   * a string = replace the cron.
   *
   * This is a double option on purpose. With a plain `Option<String>` serde
   * folds "absent" and "explicit null" together, and the repository's
   * `.or(current)` fallback then writes the old cron back — which left no
   * request at all that could stop a scheduled query.
   */
  schedule?: string | null | undefined;
  /**
   * Absent = keep the current account; a value = reassign the schedule to
   * it. Deliberately *not* a double option: there is no request that
   * detaches an account while leaving the schedule active, because that
   * would be a schedule nothing can authorize. Clearing the `schedule`
   * clears this alongside it.
   */
  serviceAccountId?: string | null | undefined;
  sqlText?: string | null | undefined;
  /**
   * Omitted leaves suspended state unchanged. `Some(false)` (an explicit
   * resume) with no schedule text change also recomputes `next_run_at`
   * fresh from now, rather than firing immediately on a stale, long-past
   * value.
   */
  suspended?: boolean | null | undefined;
  tags?: string[] | null | undefined;
  title?: string | null | undefined;
  visibility?: string | null | undefined;
}

/** Converts `UpdateSavedQueryRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateSavedQueryRequestSerializer = {
  parse(json: any): UpdateSavedQueryRequest {
    return {
      ...extraProperties(json, [
        "description",
        "schedule",
        "service_account_id",
        "sql_text",
        "suspended",
        "tags",
        "title",
        "visibility",
      ]),
      description: json["description"],
      schedule: json["schedule"],
      serviceAccountId: json["service_account_id"],
      sqlText: json["sql_text"],
      suspended: json["suspended"],
      tags: json["tags"],
      title: json["title"],
      visibility: json["visibility"],
    };
  },

  serialize(value: UpdateSavedQueryRequest): any {
    return {
      ...extraProperties(value, [
        "description",
        "schedule",
        "serviceAccountId",
        "sqlText",
        "suspended",
        "tags",
        "title",
        "visibility",
      ]),
      description: value.description,
      schedule: value.schedule,
      service_account_id: value.serviceAccountId,
      sql_text: value.sqlText,
      suspended: value.suspended,
      tags: value.tags,
      title: value.title,
      visibility: value.visibility,
    };
  },
};
