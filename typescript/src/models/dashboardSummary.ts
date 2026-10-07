// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
import { type DashboardStatus, DashboardStatusSerializer } from "./dashboardStatus.js";
/** List-item projection — widgets omitted so the list page stays light. */
export interface DashboardSummary {
  containerAppId?: string | null | undefined;
  createdAt: Date;
  createdBy: string;
  /** Set on trash listings only. */
  deletedAt?: Date | null | undefined;
  description?: string | null | undefined;
  harborId?: string | null | undefined;
  id: string;
  name: string;
  organizationId: string;
  status: DashboardStatus;
  updatedAt: Date;
  widgetCount: number;
}

/** Converts `DashboardSummary` values from (`parse`) and to (`serialize`) their JSON form. */
export const DashboardSummarySerializer = {
  parse(json: any): DashboardSummary {
    return {
      ...extraProperties(json, [
        "container_app_id",
        "created_at",
        "created_by",
        "deleted_at",
        "description",
        "harbor_id",
        "id",
        "name",
        "organization_id",
        "status",
        "updated_at",
        "widget_count",
      ]),
      containerAppId: json["container_app_id"],
      createdAt: parseDateTime(json["created_at"]),
      createdBy: json["created_by"],
      deletedAt:
        json["deleted_at"] != null
          ? parseDateTime(json["deleted_at"])
          : json["deleted_at"],
      description: json["description"],
      harborId: json["harbor_id"],
      id: json["id"],
      name: json["name"],
      organizationId: json["organization_id"],
      status: DashboardStatusSerializer.parse(json["status"]),
      updatedAt: parseDateTime(json["updated_at"]),
      widgetCount: json["widget_count"],
    };
  },

  serialize(value: DashboardSummary): any {
    return {
      ...extraProperties(value, [
        "containerAppId",
        "createdAt",
        "createdBy",
        "deletedAt",
        "description",
        "harborId",
        "id",
        "name",
        "organizationId",
        "status",
        "updatedAt",
        "widgetCount",
      ]),
      container_app_id: value.containerAppId,
      created_at: value.createdAt,
      created_by: value.createdBy,
      deleted_at: value.deletedAt,
      description: value.description,
      harbor_id: value.harborId,
      id: value.id,
      name: value.name,
      organization_id: value.organizationId,
      status: DashboardStatusSerializer.serialize(value.status),
      updated_at: value.updatedAt,
      widget_count: value.widgetCount,
    };
  },
};
