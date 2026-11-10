// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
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
  status: DashboardStatus | (string & {});
  updatedAt: Date;
  widgetCount: number;
}

/** Converts `DashboardSummary` values from (`parse`) and to (`serialize`) their JSON form. */
export const DashboardSummarySerializer = {
  parse(json: any, path = "$"): DashboardSummary {
    decodeObject(json, path);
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
      containerAppId:
        json["container_app_id"] != null
          ? decodeString(json["container_app_id"], path, "container_app_id")
          : json["container_app_id"],
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      createdBy: decodeString(json["created_by"], path, "created_by"),
      deletedAt:
        json["deleted_at"] != null
          ? decodeDateTime(json["deleted_at"], path, "deleted_at")
          : json["deleted_at"],
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      harborId:
        json["harbor_id"] != null
          ? decodeString(json["harbor_id"], path, "harbor_id")
          : json["harbor_id"],
      id: decodeString(json["id"], path, "id"),
      name: decodeString(json["name"], path, "name"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      status: DashboardStatusSerializer.parse(json["status"], decodePath(path, "status")),
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
      widgetCount: decodeInteger(json["widget_count"], path, "widget_count"),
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
