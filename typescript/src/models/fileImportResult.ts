// this file is @generated
import { extraProperties } from "../json.js";
import { type ImportFileFormat, ImportFileFormatSerializer } from "./importFileFormat.js";
import { type ImportedColumn, ImportedColumnSerializer } from "./importedColumn.js";

export interface FileImportResult {
  /** `true` if the rows were appended to a table that already existed. */
  appended: boolean;
  columns: ImportedColumn[];
  format: ImportFileFormat;
  rowsImported: number;
  /** `catalog.schema` the table lives in. */
  schemaFullName: string;
  /** The sheet imported, for a workbook. */
  sheet?: string | null | undefined;
  tableName: string;
}

/** Converts `FileImportResult` values from (`parse`) and to (`serialize`) their JSON form. */
export const FileImportResultSerializer = {
  parse(json: any): FileImportResult {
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
      appended: json["appended"],
      columns: json["columns"].map((item: any) => ImportedColumnSerializer.parse(item)),
      format: ImportFileFormatSerializer.parse(json["format"]),
      rowsImported: json["rows_imported"],
      schemaFullName: json["schema_full_name"],
      sheet: json["sheet"],
      tableName: json["table_name"],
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
