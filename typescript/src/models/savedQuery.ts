// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
import { type ScheduleState, ScheduleStateSerializer } from "./scheduleState.js";

export interface SavedQuery {
  createdAt: Date;
  createdBy: string;
  dataDockId: string;
  description?: string | null | undefined;
  id: string;
  organizationId: string;
  schedule?: ScheduleState | null | undefined;
  sqlText: string;
  tags: string[];
  title: string;
  updatedAt: Date;
  visibility: string;
}

/** Converts `SavedQuery` values from (`parse`) and to (`serialize`) their JSON form. */
export const SavedQuerySerializer = {
  parse(json: any): SavedQuery {
    return {
      ...extraProperties(json, [
        "created_at",
        "created_by",
        "data_dock_id",
        "description",
        "id",
        "organization_id",
        "schedule",
        "sql_text",
        "tags",
        "title",
        "updated_at",
        "visibility",
      ]),
      createdAt: parseDateTime(json["created_at"]),
      createdBy: json["created_by"],
      dataDockId: json["data_dock_id"],
      description: json["description"],
      id: json["id"],
      organizationId: json["organization_id"],
      schedule:
        json["schedule"] != null
          ? ScheduleStateSerializer.parse(json["schedule"])
          : json["schedule"],
      sqlText: json["sql_text"],
      tags: json["tags"],
      title: json["title"],
      updatedAt: parseDateTime(json["updated_at"]),
      visibility: json["visibility"],
    };
  },

  serialize(value: SavedQuery): any {
    return {
      ...extraProperties(value, [
        "createdAt",
        "createdBy",
        "dataDockId",
        "description",
        "id",
        "organizationId",
        "schedule",
        "sqlText",
        "tags",
        "title",
        "updatedAt",
        "visibility",
      ]),
      created_at: value.createdAt,
      created_by: value.createdBy,
      data_dock_id: value.dataDockId,
      description: value.description,
      id: value.id,
      organization_id: value.organizationId,
      schedule:
        value.schedule != null
          ? ScheduleStateSerializer.serialize(value.schedule)
          : value.schedule,
      sql_text: value.sqlText,
      tags: value.tags,
      title: value.title,
      updated_at: value.updatedAt,
      visibility: value.visibility,
    };
  },
};
