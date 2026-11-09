// this file is @generated
import { decodeString } from "../decode.js";
/** How a numeric cell is displayed (issue #2959). */
export const ValueFormat = {
  Number: "number",
  Currency: "currency",
  Percent: "percent",
  Duration: "duration",
} as const;
export type ValueFormat = (typeof ValueFormat)[keyof typeof ValueFormat];

/** Converts `ValueFormat` values from (`parse`) and to (`serialize`) their JSON form. */
export const ValueFormatSerializer = {
  parse(json: any, path = "$"): ValueFormat {
    return decodeString(json, path) as ValueFormat;
  },

  serialize(value: ValueFormat | (string & {})): any {
    return value;
  },
};
