// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type FileColumn, FileColumnSerializer } from "./fileColumn.js";
import { type IntakeFormat, IntakeFormatSerializer } from "./intakeFormat.js";
/** What the Assistant is told about a file: never the file itself. */
export interface FileSummary {
  columns: FileColumn[];
  fileName: string;
  format: IntakeFormat;
  /** Columns left out of `columns` (a sheet wider than [`COLUMNS_MAX`]). */
  moreColumns?: number | undefined;
  /** Data rows, header excluded. */
  rowCount: number;
  /** The first rows, one value per column of `columns` (`null` for an empty cell). */
  samples: (string | null)[][];
  /** The worksheet read, for a workbook (its first one). */
  sheet?: string | null | undefined;
}

/** Converts `FileSummary` values from (`parse`) and to (`serialize`) their JSON form. */
export const FileSummarySerializer = {
  parse(json: any, path = "$"): FileSummary {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "columns",
        "file_name",
        "format",
        "more_columns",
        "row_count",
        "samples",
        "sheet",
      ]),
      columns: decodeList(
        json["columns"],
        path,
        "columns",
        (item: any, p: string, i: number) =>
          FileColumnSerializer.parse(item, decodePath(p, i))
      ),
      fileName: decodeString(json["file_name"], path, "file_name"),
      format: IntakeFormatSerializer.parse(json["format"], decodePath(path, "format")),
      moreColumns:
        json["more_columns"] != null
          ? decodeInteger(json["more_columns"], path, "more_columns")
          : undefined,
      rowCount: decodeInteger(json["row_count"], path, "row_count"),
      samples: decodeList(
        json["samples"],
        path,
        "samples",
        (item: any, p: string, i: number) =>
          decodeList(item, p, i, (item: any, p: string, i: number) =>
            item == null ? null : decodeString(item, p, i)
          )
      ),
      sheet:
        json["sheet"] != null
          ? decodeString(json["sheet"], path, "sheet")
          : json["sheet"],
    };
  },

  serialize(value: FileSummary): any {
    return {
      ...extraProperties(value, [
        "columns",
        "fileName",
        "format",
        "moreColumns",
        "rowCount",
        "samples",
        "sheet",
      ]),
      columns: value.columns.map((item: any) => FileColumnSerializer.serialize(item)),
      file_name: value.fileName,
      format: IntakeFormatSerializer.serialize(value.format),
      more_columns: value.moreColumns,
      row_count: value.rowCount,
      samples: value.samples,
      sheet: value.sheet,
    };
  },
};
