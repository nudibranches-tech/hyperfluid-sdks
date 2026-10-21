// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeList, decodeObject } from "../decode.js";

export interface ResultsPage {
  hasMore: boolean;
  rows: unknown[][];
  totalRows: number;
}

/** Converts `ResultsPage` values from (`parse`) and to (`serialize`) their JSON form. */
export const ResultsPageSerializer = {
  parse(json: any, path = "$"): ResultsPage {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["has_more", "rows", "total_rows"]),
      hasMore: decodeBoolean(json["has_more"], path, "has_more"),
      rows: decodeList(json["rows"], path, "rows", (item: any, p: string, i: number) =>
        decodeList(item, p, i, (item: any) => item)
      ),
      totalRows: decodeInteger(json["total_rows"], path, "total_rows"),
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
