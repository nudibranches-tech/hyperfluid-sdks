// this file is @generated
/** The Trino type a column is created with. */
export const ImportColumnType = {
  Varchar: "varchar",
  Bigint: "bigint",
  Double: "double",
  Boolean: "boolean",
  Date: "date",
  Timestamp: "timestamp",
} as const;
export type ImportColumnType =
  | (typeof ImportColumnType)[keyof typeof ImportColumnType]
  | (string & {});

/** Converts `ImportColumnType` values from (`parse`) and to (`serialize`) their JSON form. */
export const ImportColumnTypeSerializer = {
  parse(json: any): ImportColumnType {
    return json;
  },

  serialize(value: ImportColumnType): any {
    return value;
  },
};
