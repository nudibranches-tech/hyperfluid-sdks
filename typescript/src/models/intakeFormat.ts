// this file is @generated
import { decodeString } from "../decode.js";
/** The kind of file read. */
export const IntakeFormat = {
  Csv: "csv",
  Xlsx: "xlsx",
} as const;
export type IntakeFormat = (typeof IntakeFormat)[keyof typeof IntakeFormat];

/** Converts `IntakeFormat` values from (`parse`) and to (`serialize`) their JSON form. */
export const IntakeFormatSerializer = {
  parse(json: any, path = "$"): IntakeFormat {
    return decodeString(json, path) as IntakeFormat;
  },

  serialize(value: IntakeFormat | (string & {})): any {
    return value;
  },
};
