// this file is @generated
import { decodeString } from "../decode.js";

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
export type Unit = (typeof Unit)[keyof typeof Unit];

/** Converts `Unit` values from (`parse`) and to (`serialize`) their JSON form. */
export const UnitSerializer = {
  parse(json: any, path = "$"): Unit {
    return decodeString(json, path) as Unit;
  },

  serialize(value: Unit | (string & {})): any {
    return value;
  },
};
