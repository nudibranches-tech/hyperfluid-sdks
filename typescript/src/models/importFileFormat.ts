// this file is @generated
import { decodeString } from "../decode.js";
/** The file format, as the API names it. */
export const ImportFileFormat = {
  Csv: "csv",
  Xlsx: "xlsx",
  Xlsb: "xlsb",
  Xls: "xls",
  Ods: "ods",
} as const;
export type ImportFileFormat =
  | (typeof ImportFileFormat)[keyof typeof ImportFileFormat]
  | (string & {});

/** Converts `ImportFileFormat` values from (`parse`) and to (`serialize`) their JSON form. */
export const ImportFileFormatSerializer = {
  parse(json: any, path = "$"): ImportFileFormat {
    return decodeString(json, path);
  },

  serialize(value: ImportFileFormat): any {
    return value;
  },
};
