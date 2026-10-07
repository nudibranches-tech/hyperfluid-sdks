// this file is @generated
import { extraProperties } from "../json.js";
/**
 * Maps result-set columns to visual channels. Which fields matter depends on
 * the chart type (`stat` reads `value`, `pie` reads `category`+`value`,
 * cartesian charts read `x`+`y`).
 */
export interface ChartEncodings {
  /** Column holding the slice/category label (pie). */
  category?: string | null | undefined;
  /** Column holding the measure (pie, stat). */
  value?: string | null | undefined;
  /** Column for the x axis (cartesian charts). */
  x?: string | null | undefined;
  /** Columns for the y series (cartesian charts, one line/bar per column). */
  y?: string[] | undefined;
}

/** Converts `ChartEncodings` values from (`parse`) and to (`serialize`) their JSON form. */
export const ChartEncodingsSerializer = {
  parse(json: any): ChartEncodings {
    return {
      ...extraProperties(json, ["category", "value", "x", "y"]),
      category: json["category"],
      value: json["value"],
      x: json["x"],
      y: json["y"],
    };
  },

  serialize(value: ChartEncodings): any {
    return {
      ...extraProperties(value, ["category", "value", "x", "y"]),
      category: value.category,
      value: value.value,
      x: value.x,
      y: value.y,
    };
  },
};
