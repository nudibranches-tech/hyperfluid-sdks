// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Sortable columns of the secrets list. A closed vocabulary: the repository
 * maps each variant to a fixed `ORDER BY` fragment, so caller input never
 * reaches the SQL. No `sort` keeps the default order, by name.
 */
export const SecretSort = {
  Name: "name",
  SecretType: "secret_type",
  CreatedBy: "created_by",
  CreatedAt: "created_at",
} as const;
export type SecretSort = (typeof SecretSort)[keyof typeof SecretSort];

/** Converts `SecretSort` values from (`parse`) and to (`serialize`) their JSON form. */
export const SecretSortSerializer = {
  parse(json: any, path = "$"): SecretSort {
    return decodeString(json, path) as SecretSort;
  },

  serialize(value: SecretSort | (string & {})): any {
    return value;
  },
};
