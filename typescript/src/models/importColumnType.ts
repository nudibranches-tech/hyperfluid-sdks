// this file is @generated
import { decodeString } from "../decode.js";
/** The Trino type a column is created with. */
export const ImportColumnType = {
  Varchar: "varchar",
  Bigint: "bigint",
  Double: "double",
  Boolean: "boolean",
  Date: "date",
  Timestamp: "timestamp",
} as const;
export type ImportColumnType = (typeof ImportColumnType)[keyof typeof ImportColumnType];

/** Converts `ImportColumnType` values from (`parse`) and to (`serialize`) their JSON form. */
export const ImportColumnTypeSerializer = {
  parse(json: any, path = "$"): ImportColumnType {
    return decodeString(json, path) as ImportColumnType;
  },

  serialize(value: ImportColumnType | (string & {})): any {
    return value;
  },
};
