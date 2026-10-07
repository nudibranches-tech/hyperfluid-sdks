// this file is @generated
import { extraProperties } from "../json.js";
import { type WidgetChart, WidgetChartSerializer } from "./widgetChart.js";
/**
 * A widget proposal: everything but id/layout, which the client assigns when
 * the user pins it.
 */
export interface CopilotWidgetProposal {
  chart: WidgetChart;
  dataDockId: string;
  sql: string;
  title: string;
}

/** Converts `CopilotWidgetProposal` values from (`parse`) and to (`serialize`) their JSON form. */
export const CopilotWidgetProposalSerializer = {
  parse(json: any): CopilotWidgetProposal {
    return {
      ...extraProperties(json, ["chart", "data_dock_id", "sql", "title"]),
      chart: WidgetChartSerializer.parse(json["chart"]),
      dataDockId: json["data_dock_id"],
      sql: json["sql"],
      title: json["title"],
    };
  },

  serialize(value: CopilotWidgetProposal): any {
    return {
      ...extraProperties(value, ["chart", "dataDockId", "sql", "title"]),
      chart: WidgetChartSerializer.serialize(value.chart),
      data_dock_id: value.dataDockId,
      sql: value.sql,
      title: value.title,
    };
  },
};
