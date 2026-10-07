// this file is @generated

export const Unit = {
  Cores: "cores",
  Bytes: "bytes",
  BytesPerSecond: "bytes_per_second",
  Percent: "percent",
  Seconds: "seconds",
  RequestsPerSecond: "requests_per_second",
  TokensPerSecond: "tokens_per_second",
  Count: "count",
  OpsPerSecond: "ops_per_second",
} as const;
export type Unit = (typeof Unit)[keyof typeof Unit] | (string & {});

/** Converts `Unit` values from (`parse`) and to (`serialize`) their JSON form. */
export const UnitSerializer = {
  parse(json: any): Unit {
    return json;
  },

  serialize(value: Unit): any {
    return value;
  },
};
