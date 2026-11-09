// this file is @generated
import { decodeString } from "../decode.js";

export const DataDockType = {
  Trino: "trino",
  ObjectStorage: "object_storage",
  S3Gateway: "s3_gateway",
} as const;
export type DataDockType = (typeof DataDockType)[keyof typeof DataDockType];

/** Converts `DataDockType` values from (`parse`) and to (`serialize`) their JSON form. */
export const DataDockTypeSerializer = {
  parse(json: any, path = "$"): DataDockType {
    return decodeString(json, path) as DataDockType;
  },

  serialize(value: DataDockType | (string & {})): any {
    return value;
  },
};
