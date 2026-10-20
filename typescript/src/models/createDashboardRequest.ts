// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type DashboardVariable,
  DashboardVariableSerializer,
} from "./dashboardVariable.js";
import { type DashboardWidget, DashboardWidgetSerializer } from "./dashboardWidget.js";

export interface CreateDashboardRequest {
  /**
   * Attach the dashboard to a Container App of the same organization and
   * Harbor (issue #4727).
   */
  containerAppId?: string | null | undefined;
  description?: string | null | undefined;
  name: string;
  refreshIntervalSeconds?: number | null | undefined;
  variables?: DashboardVariable[] | undefined;
  widgets?: DashboardWidget[] | undefined;
}

/** Converts `CreateDashboardRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateDashboardRequestSerializer = {
  parse(json: any, path = "$"): CreateDashboardRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "container_app_id",
        "description",
        "name",
        "refresh_interval_seconds",
        "variables",
        "widgets",
      ]),
      containerAppId:
        json["container_app_id"] != null
          ? decodeString(json["container_app_id"], path, "container_app_id")
          : json["container_app_id"],
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      name: decodeString(json["name"], path, "name"),
      refreshIntervalSeconds:
        json["refresh_interval_seconds"] != null
          ? decodeInteger(
              json["refresh_interval_seconds"],
              path,
              "refresh_interval_seconds"
            )
          : json["refresh_interval_seconds"],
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
      widgets:
        json["widgets"] != null
          ? decodeList(
              json["widgets"],
              path,
              "widgets",
              (item: any, p: string, i: number) =>
                DashboardWidgetSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
    };
  },

  serialize(value: CreateDashboardRequest): any {
    return {
      ...extraProperties(value, [
        "containerAppId",
        "description",
        "name",
        "refreshIntervalSeconds",
        "variables",
        "widgets",
      ]),
      container_app_id: value.containerAppId,
      description: value.description,
      name: value.name,
      refresh_interval_seconds: value.refreshIntervalSeconds,
      variables:
        value.variables != null
          ? value.variables.map((item: any) =>
              DashboardVariableSerializer.serialize(item)
            )
          : undefined,
      widgets:
        value.widgets != null
          ? value.widgets.map((item: any) => DashboardWidgetSerializer.serialize(item))
          : undefined,
    };
  },
};
