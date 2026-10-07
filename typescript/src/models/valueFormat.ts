// this file is @generated
/** How a numeric cell is displayed (issue #2959). */
export const ValueFormat = {
  Number: "number",
  Currency: "currency",
  Percent: "percent",
  Duration: "duration",
} as const;
export type ValueFormat = (typeof ValueFormat)[keyof typeof ValueFormat] | (string & {});

/** Converts `ValueFormat` values from (`parse`) and to (`serialize`) their JSON form. */
export const ValueFormatSerializer = {
  parse(json: any): ValueFormat {
    return json;
  },

  serialize(value: ValueFormat): any {
    return value;
  },
};
