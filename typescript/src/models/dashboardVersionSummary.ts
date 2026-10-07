// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";

export interface DashboardVersionSummary {
  createdAt: Date;
  createdBy: string;
  name: string;
  versionNo: number;
  widgetCount: number;
}

/** Converts `DashboardVersionSummary` values from (`parse`) and to (`serialize`) their JSON form. */
export const DashboardVersionSummarySerializer = {
  parse(json: any): DashboardVersionSummary {
    return {
      ...extraProperties(json, [
        "created_at",
        "created_by",
        "name",
        "version_no",
        "widget_count",
      ]),
      createdAt: parseDateTime(json["created_at"]),
      createdBy: json["created_by"],
      name: json["name"],
      versionNo: json["version_no"],
      widgetCount: json["widget_count"],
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
