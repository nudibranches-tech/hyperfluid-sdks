// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Sortable columns of the saved-queries list. A closed vocabulary rather
 * than a free-text column name: the repository maps each variant to a fixed
 * `ORDER BY` fragment, so caller input never reaches the SQL string.
 */
export const SavedQuerySort = {
  NextRun: "next_run",
  LastRun: "last_run",
  Title: "title",
  Failures: "failures",
  UpdatedAt: "updated_at",
} as const;
export type SavedQuerySort =
  | (typeof SavedQuerySort)[keyof typeof SavedQuerySort]
  | (string & {});

/** Converts `SavedQuerySort` values from (`parse`) and to (`serialize`) their JSON form. */
export const SavedQuerySortSerializer = {
  parse(json: any, path = "$"): SavedQuerySort {
    return decodeString(json, path);
  },

  serialize(value: SavedQuerySort): any {
    return value;
  },
};
