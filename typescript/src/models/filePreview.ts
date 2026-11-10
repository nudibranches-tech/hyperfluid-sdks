// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type ImportFileFormat, ImportFileFormatSerializer } from "./importFileFormat.js";
import { type SheetPreview, SheetPreviewSerializer } from "./sheetPreview.js";

export interface FilePreview {
  format: ImportFileFormat | (string & {});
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
  parse(json: any, path = "$"): FilePreview {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["format", "separator", "sheets"]),
      format: ImportFileFormatSerializer.parse(
        json["format"],
        decodePath(path, "format")
      ),
      separator:
        json["separator"] != null
          ? decodeString(json["separator"], path, "separator")
          : json["separator"],
      sheets: decodeList(
        json["sheets"],
        path,
        "sheets",
        (item: any, p: string, i: number) =>
          SheetPreviewSerializer.parse(item, decodePath(p, i))
      ),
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
