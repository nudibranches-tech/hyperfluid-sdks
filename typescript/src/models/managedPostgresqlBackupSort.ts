// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Sortable columns of an instance's backup list. A closed vocabulary: the
 * repository maps each variant to a fixed `ORDER BY` fragment, so caller
 * input never reaches the SQL. No `sort` keeps the default, newest backup
 * first (`created_at` descending).
 */
export const ManagedPostgresqlBackupSort = {
  Name: "name",
  Phase: "phase",
  StartedAt: "started_at",
  Duration: "duration",
  SizeBytes: "size_bytes",
} as const;
export type ManagedPostgresqlBackupSort =
  (typeof ManagedPostgresqlBackupSort)[keyof typeof ManagedPostgresqlBackupSort];

/** Converts `ManagedPostgresqlBackupSort` values from (`parse`) and to (`serialize`) their JSON form. */
export const ManagedPostgresqlBackupSortSerializer = {
  parse(json: any, path = "$"): ManagedPostgresqlBackupSort {
    return decodeString(json, path) as ManagedPostgresqlBackupSort;
  },

  serialize(value: ManagedPostgresqlBackupSort | (string & {})): any {
    return value;
  },
};
