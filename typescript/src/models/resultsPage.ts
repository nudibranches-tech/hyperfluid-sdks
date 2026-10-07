// this file is @generated
import { extraProperties } from "../json.js";

export interface ResultsPage {
  hasMore: boolean;
  rows: unknown[][];
  totalRows: number;
}

/** Converts `ResultsPage` values from (`parse`) and to (`serialize`) their JSON form. */
export const ResultsPageSerializer = {
  parse(json: any): ResultsPage {
    return {
      ...extraProperties(json, ["has_more", "rows", "total_rows"]),
      hasMore: json["has_more"],
      rows: json["rows"],
      totalRows: json["total_rows"],
    };
  },

  serialize(value: ResultsPage): any {
    return {
      ...extraProperties(value, ["hasMore", "rows", "totalRows"]),
      has_more: value.hasMore,
      rows: value.rows,
      total_rows: value.totalRows,
    };
  },
};
