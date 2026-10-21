// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type CopilotRepairContext,
  CopilotRepairContextSerializer,
} from "./copilotRepairContext.js";
import { type CopilotTurn, CopilotTurnSerializer } from "./copilotTurn.js";
import { type DashboardWidget, DashboardWidgetSerializer } from "./dashboardWidget.js";

export interface CopilotGenerateRequest {
  currentWidget?: DashboardWidget | null | undefined;
  /** Data Dock whose schema grounds the generation. */
  dataDockId: string;
  /**
   * Titles of widgets already on the dashboard, so the copilot avoids
   * duplicates and builds complementary ones (issue #2955).
   */
  existingWidgetTitles?: string[] | undefined;
  /** Prior conversation turns for context (issue #2955). Bounded server-side. */
  history?: CopilotTurn[] | undefined;
  /** Model override; defaults to the platform's generation model. */
  model?: string | null | undefined;
  /**
   * The user's natural-language ask ("bed occupancy by service, monthly").
   * May be empty when `repair` drives the request.
   */
  prompt?: string | undefined;
  repair?: CopilotRepairContext | null | undefined;
}

/** Converts `CopilotGenerateRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CopilotGenerateRequestSerializer = {
  parse(json: any, path = "$"): CopilotGenerateRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "current_widget",
        "data_dock_id",
        "existing_widget_titles",
        "history",
        "model",
        "prompt",
        "repair",
      ]),
      currentWidget:
        json["current_widget"] != null
          ? DashboardWidgetSerializer.parse(
              json["current_widget"],
              decodePath(path, "current_widget")
            )
          : json["current_widget"],
      dataDockId: decodeString(json["data_dock_id"], path, "data_dock_id"),
      existingWidgetTitles:
        json["existing_widget_titles"] != null
          ? decodeList(
              json["existing_widget_titles"],
              path,
              "existing_widget_titles",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      history:
        json["history"] != null
          ? decodeList(
              json["history"],
              path,
              "history",
              (item: any, p: string, i: number) =>
                CopilotTurnSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      model:
        json["model"] != null
          ? decodeString(json["model"], path, "model")
          : json["model"],
      prompt:
        json["prompt"] != null ? decodeString(json["prompt"], path, "prompt") : undefined,
      repair:
        json["repair"] != null
          ? CopilotRepairContextSerializer.parse(
              json["repair"],
              decodePath(path, "repair")
            )
          : json["repair"],
    };
  },

  serialize(value: CopilotGenerateRequest): any {
    return {
      ...extraProperties(value, [
        "currentWidget",
        "dataDockId",
        "existingWidgetTitles",
        "history",
        "model",
        "prompt",
        "repair",
      ]),
      current_widget:
        value.currentWidget != null
          ? DashboardWidgetSerializer.serialize(value.currentWidget)
          : value.currentWidget,
      data_dock_id: value.dataDockId,
      existing_widget_titles: value.existingWidgetTitles,
      history:
        value.history != null
          ? value.history.map((item: any) => CopilotTurnSerializer.serialize(item))
          : undefined,
      model: value.model,
      prompt: value.prompt,
      repair:
        value.repair != null
          ? CopilotRepairContextSerializer.serialize(value.repair)
          : value.repair,
    };
  },
};
