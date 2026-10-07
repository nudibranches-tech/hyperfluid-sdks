// this file is @generated
import { extraProperties } from "../json.js";
import { type ImportFileFormat, ImportFileFormatSerializer } from "./importFileFormat.js";
import { type SheetPreview, SheetPreviewSerializer } from "./sheetPreview.js";

export interface FilePreview {
  format: ImportFileFormat;
  /** CSV only: the delimiter used — the one sent, or the one guessed. */
  separator?: string | null | undefined;
  /**
   * One entry per worksheet, in workbook order; a single entry, with no
   * name, for a CSV.
   */
  sheets: SheetPreview[];
}

/** Converts `FilePreview` values from (`parse`) and to (`serialize`) their JSON form. */
export const FilePreviewSerializer = {
  parse(json: any): FilePreview {
    return {
      ...extraProperties(json, ["format", "separator", "sheets"]),
      format: ImportFileFormatSerializer.parse(json["format"]),
      separator: json["separator"],
      sheets: json["sheets"].map((item: any) => SheetPreviewSerializer.parse(item)),
    };
  },

  serialize(value: FilePreview): any {
    return {
      ...extraProperties(value, ["format", "separator", "sheets"]),
      format: ImportFileFormatSerializer.serialize(value.format),
      separator: value.separator,
      sheets: value.sheets.map((item: any) => SheetPreviewSerializer.serialize(item)),
    };
  },
};
