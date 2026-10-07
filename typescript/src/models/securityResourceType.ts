// this file is @generated
/** Type of resource being accessed. */
export const SecurityResourceType = {
  Catalog: "catalog",
  Schema: "schema",
  Table: "table",
  Column: "column",
} as const;
export type SecurityResourceType =
  | (typeof SecurityResourceType)[keyof typeof SecurityResourceType]
  | (string & {});

/** Converts `SecurityResourceType` values from (`parse`) and to (`serialize`) their JSON form. */
export const SecurityResourceTypeSerializer = {
  parse(json: any): SecurityResourceType {
    return json;
  },

  serialize(value: SecurityResourceType): any {
    return value;
  },
};
