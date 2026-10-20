// this file is @generated
import { extraProperties } from "../json.js";
import {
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

export interface UpdateDashboardRequest {
  /**
   * Attach the dashboard to a Container App (issue #4727). Omit to leave
   * unchanged; like the refresh interval, it cannot be cleared through this
   * request.
   */
  containerAppId?: string | null | undefined;
  description?: string | null | undefined;
  name?: string | null | undefined;
  /**
   * Set to `Some(None)` semantics via a sentinel is avoided — send the new
   * interval, or omit to leave unchanged (issue #2958).
   */
  refreshIntervalSeconds?: number | null | undefined;
  status?: DashboardStatus | null | undefined;
  /** Full replacement of the variable list when present (issue #2948). */
  variables?: DashboardVariable[] | null | undefined;
  /**
   * Full replacement of the widget list when present (the spec is one
   * document; partial widget patches are a client-side concern).
   */
  widgets?: DashboardWidget[] | null | undefined;
}

/** Converts `UpdateDashboardRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateDashboardRequestSerializer = {
  parse(json: any, path = "$"): UpdateDashboardRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "container_app_id",
        "description",
        "name",
        "refresh_interval_seconds",
        "status",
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
      name:
        json["name"] != null ? decodeString(json["name"], path, "name") : json["name"],
      refreshIntervalSeconds:
        json["refresh_interval_seconds"] != null
          ? decodeInteger(
              json["refresh_interval_seconds"],
              path,
              "refresh_interval_seconds"
            )
          : json["refresh_interval_seconds"],
      status:
        json["status"] != null
          ? DashboardStatusSerializer.parse(json["status"], decodePath(path, "status"))
          : json["status"],
      variables:
        json["variables"] != null
          ? decodeList(
              json["variables"],
              path,
              "variables",
              (item: any, p: string, i: number) =>
                DashboardVariableSerializer.parse(item, decodePath(p, i))
            )
          : json["variables"],
      widgets:
        json["widgets"] != null
          ? decodeList(
              json["widgets"],
              path,
              "widgets",
              (item: any, p: string, i: number) =>
                DashboardWidgetSerializer.parse(item, decodePath(p, i))
            )
          : json["widgets"],
    };
  },

  serialize(value: UpdateDashboardRequest): any {
    return {
      ...extraProperties(value, [
        "containerAppId",
        "description",
        "name",
        "refreshIntervalSeconds",
        "status",
        "variables",
        "widgets",
      ]),
      container_app_id: value.containerAppId,
      description: value.description,
      name: value.name,
      refresh_interval_seconds: value.refreshIntervalSeconds,
      status:
        value.status != null
          ? DashboardStatusSerializer.serialize(value.status)
          : value.status,
      variables:
        value.variables != null
          ? value.variables.map((item: any) =>
              DashboardVariableSerializer.serialize(item)
            )
          : value.variables,
      widgets:
        value.widgets != null
          ? value.widgets.map((item: any) => DashboardWidgetSerializer.serialize(item))
          : value.widgets,
    };
  },
};
