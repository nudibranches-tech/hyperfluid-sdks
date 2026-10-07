// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
import { type DashboardStatus, DashboardStatusSerializer } from "./dashboardStatus.js";
import {
  type DashboardVariable,
  DashboardVariableSerializer,
} from "./dashboardVariable.js";
import { type DashboardWidget, DashboardWidgetSerializer } from "./dashboardWidget.js";

export interface Dashboard {
  /**
   * The Container App this dashboard belongs to, when it charts its custom
   * metrics (issue #4727).
   */
  containerAppId?: string | null | undefined;
  createdAt: Date;
  createdBy: string;
  description?: string | null | undefined;
  harborId?: string | null | undefined;
  id: string;
  name: string;
  organizationId: string;
  /** Auto-refresh cadence in seconds; `None` = manual only (issue #2958). */
  refreshIntervalSeconds?: number | null | undefined;
  specVersion: number;
  status: DashboardStatus;
  updatedAt: Date;
  /** Dashboard-level filters (issue #2948). */
  variables?: DashboardVariable[] | undefined;
  widgets: DashboardWidget[];
}

/** Converts `Dashboard` values from (`parse`) and to (`serialize`) their JSON form. */
export const DashboardSerializer = {
  parse(json: any): Dashboard {
    return {
      ...extraProperties(json, [
        "container_app_id",
        "created_at",
        "created_by",
        "description",
        "harbor_id",
        "id",
        "name",
        "organization_id",
        "refresh_interval_seconds",
        "spec_version",
        "status",
        "updated_at",
        "variables",
        "widgets",
      ]),
      containerAppId: json["container_app_id"],
      createdAt: parseDateTime(json["created_at"]),
      createdBy: json["created_by"],
      description: json["description"],
      harborId: json["harbor_id"],
      id: json["id"],
      name: json["name"],
      organizationId: json["organization_id"],
      refreshIntervalSeconds: json["refresh_interval_seconds"],
      specVersion: json["spec_version"],
      status: DashboardStatusSerializer.parse(json["status"]),
      updatedAt: parseDateTime(json["updated_at"]),
      variables:
        json["variables"] != null
          ? json["variables"].map((item: any) => DashboardVariableSerializer.parse(item))
          : undefined,
      widgets: json["widgets"].map((item: any) => DashboardWidgetSerializer.parse(item)),
    };
  },

  serialize(value: Dashboard): any {
    return {
      ...extraProperties(value, [
        "containerAppId",
        "createdAt",
        "createdBy",
        "description",
        "harborId",
        "id",
        "name",
        "organizationId",
        "refreshIntervalSeconds",
        "specVersion",
        "status",
        "updatedAt",
        "variables",
        "widgets",
      ]),
      container_app_id: value.containerAppId,
      created_at: value.createdAt,
      created_by: value.createdBy,
      description: value.description,
      harbor_id: value.harborId,
      id: value.id,
      name: value.name,
      organization_id: value.organizationId,
      refresh_interval_seconds: value.refreshIntervalSeconds,
      spec_version: value.specVersion,
      status: DashboardStatusSerializer.serialize(value.status),
      updated_at: value.updatedAt,
      variables:
        value.variables != null
          ? value.variables.map((item: any) =>
              DashboardVariableSerializer.serialize(item)
            )
          : undefined,
      widgets: value.widgets.map((item: any) =>
        DashboardWidgetSerializer.serialize(item)
      ),
    };
  },
};
