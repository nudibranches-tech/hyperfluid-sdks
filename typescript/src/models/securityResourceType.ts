// this file is @generated
import { decodeString } from "../decode.js";
/** Type of resource being accessed. */
export const SecurityResourceType = {
  Catalog: "catalog",
  Schema: "schema",
  Table: "table",
  Column: "column",
} as const;
export type SecurityResourceType =
  (typeof SecurityResourceType)[keyof typeof SecurityResourceType];

/** Converts `SecurityResourceType` values from (`parse`) and to (`serialize`) their JSON form. */
export const SecurityResourceTypeSerializer = {
  parse(json: any, path = "$"): SecurityResourceType {
    return decodeString(json, path) as SecurityResourceType;
  },

  serialize(value: SecurityResourceType | (string & {})): any {
    return value;
  },
};
