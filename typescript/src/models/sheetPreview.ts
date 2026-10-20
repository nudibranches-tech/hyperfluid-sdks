// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type ImportedColumn, ImportedColumnSerializer } from "./importedColumn.js";

export interface SheetPreview {
  /** The columns the table would get. */
  columns: ImportedColumn[];
  /**
   * Why this sheet cannot be imported (empty, header row out of range…).
   * The other fields are empty when set.
   */
  error?: string | null | undefined;
  /** 1-based rows spanned by the sheet: the valid values of `header_row`. */
  firstRow?: number | null | undefined;
  /** 1-based row number of the header, detected or as sent. */
  headerRow?: number | null | undefined;
  lastRow?: number | null | undefined;
  /** The sheet name; `null` for a CSV. */
  name?: string | null | undefined;
  /** The first data rows, one value per column, as displayed text. */
  rows: (string | null)[][];
  /** Data rows in total. */
  totalRows: number;
}

/** Converts `SheetPreview` values from (`parse`) and to (`serialize`) their JSON form. */
export const SheetPreviewSerializer = {
  parse(json: any, path = "$"): SheetPreview {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "columns",
        "error",
        "first_row",
        "header_row",
        "last_row",
        "name",
        "rows",
        "total_rows",
      ]),
      columns: decodeList(
        json["columns"],
        path,
        "columns",
        (item: any, p: string, i: number) =>
          ImportedColumnSerializer.parse(item, decodePath(p, i))
      ),
      error:
        json["error"] != null
          ? decodeString(json["error"], path, "error")
          : json["error"],
      firstRow:
        json["first_row"] != null
          ? decodeInteger(json["first_row"], path, "first_row")
          : json["first_row"],
      headerRow:
        json["header_row"] != null
          ? decodeInteger(json["header_row"], path, "header_row")
          : json["header_row"],
      lastRow:
        json["last_row"] != null
          ? decodeInteger(json["last_row"], path, "last_row")
          : json["last_row"],
      name:
        json["name"] != null ? decodeString(json["name"], path, "name") : json["name"],
      rows: decodeList(json["rows"], path, "rows", (item: any, p: string, i: number) =>
        decodeList(item, p, i, (item: any, p: string, i: number) =>
          item == null ? null : decodeString(item, p, i)
        )
      ),
      totalRows: decodeInteger(json["total_rows"], path, "total_rows"),
    };
  },

  serialize(value: SheetPreview): any {
    return {
      ...extraProperties(value, [
        "columns",
        "error",
        "firstRow",
        "headerRow",
        "lastRow",
        "name",
        "rows",
        "totalRows",
      ]),
      columns: value.columns.map((item: any) => ImportedColumnSerializer.serialize(item)),
      error: value.error,
      first_row: value.firstRow,
      header_row: value.headerRow,
      last_row: value.lastRow,
      name: value.name,
      rows: value.rows,
      total_rows: value.totalRows,
    };
  },
};
