// this file is @generated

export const DataDockType = {
  Trino: "trino",
  ObjectStorage: "object_storage",
  S3Gateway: "s3_gateway",
} as const;
export type DataDockType =
  | (typeof DataDockType)[keyof typeof DataDockType]
  | (string & {});

/** Converts `DataDockType` values from (`parse`) and to (`serialize`) their JSON form. */
export const DataDockTypeSerializer = {
  parse(json: any): DataDockType {
    return json;
  },

  serialize(value: DataDockType): any {
    return value;
  },
};
