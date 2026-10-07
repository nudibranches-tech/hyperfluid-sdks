// this file is @generated
import { extraProperties } from "../json.js";
/** Per-widget result of a dashboard health check (issue #2961). */
export interface WidgetHealth {
  /** The Trino validation error when `ok` is false. */
  error?: string | null | undefined;
  ok: boolean;
  title: string;
  widgetId: string;
}

/** Converts `WidgetHealth` values from (`parse`) and to (`serialize`) their JSON form. */
export const WidgetHealthSerializer = {
  parse(json: any): WidgetHealth {
    return {
      ...extraProperties(json, ["error", "ok", "title", "widget_id"]),
      error: json["error"],
      ok: json["ok"],
      title: json["title"],
      widgetId: json["widget_id"],
    };
  },

  serialize(value: WidgetHealth): any {
    return {
      ...extraProperties(value, ["error", "ok", "title", "widgetId"]),
      error: value.error,
      ok: value.ok,
      title: value.title,
      widget_id: value.widgetId,
    };
  },
};
