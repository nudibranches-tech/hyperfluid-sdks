// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import { type ChartEncodings, ChartEncodingsSerializer } from "./chartEncodings.js";
import { type ChartOptions, ChartOptionsSerializer } from "./chartOptions.js";
import { type ChartType, ChartTypeSerializer } from "./chartType.js";

export interface WidgetChart {
  chartType: ChartType;
  encodings?: ChartEncodings | undefined;
  options?: ChartOptions | null | undefined;
}

/** Converts `WidgetChart` values from (`parse`) and to (`serialize`) their JSON form. */
export const WidgetChartSerializer = {
  parse(json: any, path = "$"): WidgetChart {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["chart_type", "encodings", "options"]),
      chartType: ChartTypeSerializer.parse(
        json["chart_type"],
        decodePath(path, "chart_type")
      ),
      encodings:
        json["encodings"] != null
          ? ChartEncodingsSerializer.parse(
              json["encodings"],
              decodePath(path, "encodings")
            )
          : undefined,
      options:
        json["options"] != null
          ? ChartOptionsSerializer.parse(json["options"], decodePath(path, "options"))
          : json["options"],
    };
  },

  serialize(value: WidgetChart): any {
    return {
      ...extraProperties(value, ["chartType", "encodings", "options"]),
      chart_type: ChartTypeSerializer.serialize(value.chartType),
      encodings:
        value.encodings != null
          ? ChartEncodingsSerializer.serialize(value.encodings)
          : undefined,
      options:
        value.options != null
          ? ChartOptionsSerializer.serialize(value.options)
          : value.options,
    };
  },
};
