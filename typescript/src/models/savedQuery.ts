// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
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
  parse(json: any, path = "$"): SavedQuery {
    decodeObject(json, path);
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
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      createdBy: decodeString(json["created_by"], path, "created_by"),
      dataDockId: decodeString(json["data_dock_id"], path, "data_dock_id"),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      id: decodeString(json["id"], path, "id"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      schedule:
        json["schedule"] != null
          ? ScheduleStateSerializer.parse(json["schedule"], decodePath(path, "schedule"))
          : json["schedule"],
      sqlText: decodeString(json["sql_text"], path, "sql_text"),
      tags: decodeList(json["tags"], path, "tags", (item: any, p: string, i: number) =>
        decodeString(item, p, i)
      ),
      title: decodeString(json["title"], path, "title"),
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
      visibility: decodeString(json["visibility"], path, "visibility"),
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
