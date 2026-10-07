// this file is @generated
import { extraProperties } from "../json.js";

export interface CreateSavedQueryRequest {
  dataDockId: string;
  description?: string | null | undefined;
  /** Cron expression. Omitted or `null` means the query only runs on demand. */
  schedule?: string | null | undefined;
  /**
   * The service account the schedule runs as. Required whenever `schedule`
   * is set, ignored otherwise — an on-demand query runs on its caller's own
   * token and needs no standing identity.
   */
  serviceAccountId?: string | null | undefined;
  sqlText: string;
  tags?: string[] | null | undefined;
  title: string;
  visibility?: string | null | undefined;
}

/** Converts `CreateSavedQueryRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateSavedQueryRequestSerializer = {
  parse(json: any): CreateSavedQueryRequest {
    return {
      ...extraProperties(json, [
        "data_dock_id",
        "description",
        "schedule",
        "service_account_id",
        "sql_text",
        "tags",
        "title",
        "visibility",
      ]),
      dataDockId: json["data_dock_id"],
      description: json["description"],
      schedule: json["schedule"],
      serviceAccountId: json["service_account_id"],
      sqlText: json["sql_text"],
      tags: json["tags"],
      title: json["title"],
      visibility: json["visibility"],
    };
  },

  serialize(value: CreateSavedQueryRequest): any {
    return {
      ...extraProperties(value, [
        "dataDockId",
        "description",
        "schedule",
        "serviceAccountId",
        "sqlText",
        "tags",
        "title",
        "visibility",
      ]),
      data_dock_id: value.dataDockId,
      description: value.description,
      schedule: value.schedule,
      service_account_id: value.serviceAccountId,
      sql_text: value.sqlText,
      tags: value.tags,
      title: value.title,
      visibility: value.visibility,
    };
  },
};
