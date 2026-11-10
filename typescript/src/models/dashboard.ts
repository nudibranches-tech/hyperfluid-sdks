// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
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
  status: DashboardStatus | (string & {});
  updatedAt: Date;
  /** Dashboard-level filters (issue #2948). */
  variables?: DashboardVariable[] | undefined;
  widgets: DashboardWidget[];
}

/** Converts `Dashboard` values from (`parse`) and to (`serialize`) their JSON form. */
export const DashboardSerializer = {
  parse(json: any, path = "$"): Dashboard {
    decodeObject(json, path);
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
      containerAppId:
        json["container_app_id"] != null
          ? decodeString(json["container_app_id"], path, "container_app_id")
          : json["container_app_id"],
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      createdBy: decodeString(json["created_by"], path, "created_by"),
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
      refreshIntervalSeconds:
        json["refresh_interval_seconds"] != null
          ? decodeInteger(
              json["refresh_interval_seconds"],
              path,
              "refresh_interval_seconds"
            )
          : json["refresh_interval_seconds"],
      specVersion: decodeInteger(json["spec_version"], path, "spec_version"),
      status: DashboardStatusSerializer.parse(json["status"], decodePath(path, "status")),
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
      variables:
        json["variables"] != null
          ? decodeList(
              json["variables"],
              path,
              "variables",
              (item: any, p: string, i: number) =>
                DashboardVariableSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      widgets: decodeList(
        json["widgets"],
        path,
        "widgets",
        (item: any, p: string, i: number) =>
          DashboardWidgetSerializer.parse(item, decodePath(p, i))
      ),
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
