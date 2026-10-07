// this file is @generated
import { extraProperties } from "../json.js";
import { type DashboardWidget, DashboardWidgetSerializer } from "./dashboardWidget.js";

export interface CopilotRepairContext {
  /** The execution error surfaced by Bifrost/Trino. */
  error: string;
  widget: DashboardWidget;
}

/** Converts `CopilotRepairContext` values from (`parse`) and to (`serialize`) their JSON form. */
export const CopilotRepairContextSerializer = {
  parse(json: any): CopilotRepairContext {
    return {
      ...extraProperties(json, ["error", "widget"]),
      error: json["error"],
      widget: DashboardWidgetSerializer.parse(json["widget"]),
    };
  },

  serialize(value: CopilotRepairContext): any {
    return {
      ...extraProperties(value, ["error", "widget"]),
      error: value.error,
      widget: DashboardWidgetSerializer.serialize(value.widget),
    };
  },
};
