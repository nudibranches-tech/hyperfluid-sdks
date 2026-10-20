// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeList, decodeObject, decodeString } from "../decode.js";

export interface CreateSavedQueryRequest {
  /**
   * Whether the schedule gets its default "keeps failing" alert rule.
   * Omitted means yes.
   */
  alertOnFailure?: boolean | null | undefined;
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
  parse(json: any, path = "$"): CreateSavedQueryRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "alert_on_failure",
        "data_dock_id",
        "description",
        "schedule",
        "service_account_id",
        "sql_text",
        "tags",
        "title",
        "visibility",
      ]),
      alertOnFailure:
        json["alert_on_failure"] != null
          ? decodeBoolean(json["alert_on_failure"], path, "alert_on_failure")
          : json["alert_on_failure"],
      dataDockId: decodeString(json["data_dock_id"], path, "data_dock_id"),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      schedule:
        json["schedule"] != null
          ? decodeString(json["schedule"], path, "schedule")
          : json["schedule"],
      serviceAccountId:
        json["service_account_id"] != null
          ? decodeString(json["service_account_id"], path, "service_account_id")
          : json["service_account_id"],
      sqlText: decodeString(json["sql_text"], path, "sql_text"),
      tags:
        json["tags"] != null
          ? decodeList(json["tags"], path, "tags", (item: any, p: string, i: number) =>
              decodeString(item, p, i)
            )
          : json["tags"],
      title: decodeString(json["title"], path, "title"),
      visibility:
        json["visibility"] != null
          ? decodeString(json["visibility"], path, "visibility")
          : json["visibility"],
    };
  },

  serialize(value: CreateSavedQueryRequest): any {
    return {
      ...extraProperties(value, [
        "alertOnFailure",
        "dataDockId",
        "description",
        "schedule",
        "serviceAccountId",
        "sqlText",
        "tags",
        "title",
        "visibility",
      ]),
      alert_on_failure: value.alertOnFailure,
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
