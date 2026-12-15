// this file is @generated
import { decodeString } from "../decode.js";

export const YggResourceKind = {
  Postgres: "postgres",
  Bucket: "bucket",
  Secret: "secret",
  Model: "model",
} as const;
export type YggResourceKind = (typeof YggResourceKind)[keyof typeof YggResourceKind];

/** Converts `YggResourceKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const YggResourceKindSerializer = {
  parse(json: any, path = "$"): YggResourceKind {
    return decodeString(json, path) as YggResourceKind;
  },

  serialize(value: YggResourceKind | (string & {})): any {
    return value;
  },
};
