// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Sortable columns of an instance's import history. A closed vocabulary:
 * the repository maps each variant to a fixed `ORDER BY` fragment, so caller
 * input never reaches the SQL. No `sort` keeps the default, newest import
 * first (`created_at` descending).
 */
export const ManagedPostgresqlImportSort = {
  FileName: "file_name",
  Format: "format",
  DbUsername: "db_username",
  Phase: "phase",
  StartedAt: "started_at",
  Duration: "duration",
} as const;
export type ManagedPostgresqlImportSort =
  (typeof ManagedPostgresqlImportSort)[keyof typeof ManagedPostgresqlImportSort];

/** Converts `ManagedPostgresqlImportSort` values from (`parse`) and to (`serialize`) their JSON form. */
export const ManagedPostgresqlImportSortSerializer = {
  parse(json: any, path = "$"): ManagedPostgresqlImportSort {
    return decodeString(json, path) as ManagedPostgresqlImportSort;
  },

  serialize(value: ManagedPostgresqlImportSort | (string & {})): any {
    return value;
  },
};
