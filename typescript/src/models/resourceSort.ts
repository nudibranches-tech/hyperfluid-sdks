// this file is @generated
import { decodeString } from "../decode.js";
/**
 * The column the resource list can be ordered by. The repository maps each
 * variant to a fixed `ORDER BY` fragment, so caller input never reaches the
 * SQL. No `sort` keeps the default: name, case-insensitively, then kind and id.
 */
export const ResourceSort = {
  Name: "name",
  Kind: "kind",
  Status: "status",
  CreatedAt: "created_at",
  UpdatedAt: "updated_at",
} as const;
export type ResourceSort = (typeof ResourceSort)[keyof typeof ResourceSort];

/** Converts `ResourceSort` values from (`parse`) and to (`serialize`) their JSON form. */
export const ResourceSortSerializer = {
  parse(json: any, path = "$"): ResourceSort {
    return decodeString(json, path) as ResourceSort;
  },

  serialize(value: ResourceSort | (string & {})): any {
    return value;
  },
};
