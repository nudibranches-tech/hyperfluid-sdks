// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface DashboardVersionSummary {
  createdAt: Date;
  createdBy: string;
  name: string;
  versionNo: number;
  widgetCount: number;
}

/** Converts `DashboardVersionSummary` values from (`parse`) and to (`serialize`) their JSON form. */
export const DashboardVersionSummarySerializer = {
  parse(json: any, path = "$"): DashboardVersionSummary {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "created_at",
        "created_by",
        "name",
        "version_no",
        "widget_count",
      ]),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      createdBy: decodeString(json["created_by"], path, "created_by"),
      name: decodeString(json["name"], path, "name"),
      versionNo: decodeInteger(json["version_no"], path, "version_no"),
      widgetCount: decodeInteger(json["widget_count"], path, "widget_count"),
    };
  },

  serialize(value: DashboardVersionSummary): any {
    return {
      ...extraProperties(value, [
        "createdAt",
        "createdBy",
        "name",
        "versionNo",
        "widgetCount",
      ]),
      created_at: value.createdAt,
      created_by: value.createdBy,
      name: value.name,
      version_no: value.versionNo,
      widget_count: value.widgetCount,
    };
  },
};
