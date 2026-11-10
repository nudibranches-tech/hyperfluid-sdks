// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type ImportFileFormat, ImportFileFormatSerializer } from "./importFileFormat.js";
import { type ImportedColumn, ImportedColumnSerializer } from "./importedColumn.js";

export interface FileImportResult {
  /** `true` if the rows were appended to a table that already existed. */
  appended: boolean;
  columns: ImportedColumn[];
  format: ImportFileFormat | (string & {});
  rowsImported: number;
  /** `catalog.schema` the table lives in. */
  schemaFullName: string;
  /** The sheet imported, for a workbook. */
  sheet?: string | null | undefined;
  tableName: string;
}

/** Converts `FileImportResult` values from (`parse`) and to (`serialize`) their JSON form. */
export const FileImportResultSerializer = {
  parse(json: any, path = "$"): FileImportResult {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "appended",
        "columns",
        "format",
        "rows_imported",
        "schema_full_name",
        "sheet",
        "table_name",
      ]),
      appended: decodeBoolean(json["appended"], path, "appended"),
      columns: decodeList(
        json["columns"],
        path,
        "columns",
        (item: any, p: string, i: number) =>
          ImportedColumnSerializer.parse(item, decodePath(p, i))
      ),
      format: ImportFileFormatSerializer.parse(
        json["format"],
        decodePath(path, "format")
      ),
      rowsImported: decodeInteger(json["rows_imported"], path, "rows_imported"),
      schemaFullName: decodeString(json["schema_full_name"], path, "schema_full_name"),
      sheet:
        json["sheet"] != null
          ? decodeString(json["sheet"], path, "sheet")
          : json["sheet"],
      tableName: decodeString(json["table_name"], path, "table_name"),
    };
  },

  serialize(value: FileImportResult): any {
    return {
      ...extraProperties(value, [
        "appended",
        "columns",
        "format",
        "rowsImported",
        "schemaFullName",
        "sheet",
        "tableName",
      ]),
      appended: value.appended,
      columns: value.columns.map((item: any) => ImportedColumnSerializer.serialize(item)),
      format: ImportFileFormatSerializer.serialize(value.format),
      rows_imported: value.rowsImported,
      schema_full_name: value.schemaFullName,
      sheet: value.sheet,
      table_name: value.tableName,
    };
  },
};
