// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Dump format. Declared by the caller rather than sniffed server-side; the
 * Job's pre-flight still checks the magic bytes and fails fast on a mismatch.
 */
export const ManagedPostgresqlImportFormat = {
  Plain: "plain",
  Custom: "custom",
  Tar: "tar",
} as const;
export type ManagedPostgresqlImportFormat =
  (typeof ManagedPostgresqlImportFormat)[keyof typeof ManagedPostgresqlImportFormat];

/** Converts `ManagedPostgresqlImportFormat` values from (`parse`) and to (`serialize`) their JSON form. */
export const ManagedPostgresqlImportFormatSerializer = {
  parse(json: any, path = "$"): ManagedPostgresqlImportFormat {
    return decodeString(json, path) as ManagedPostgresqlImportFormat;
  },

  serialize(value: ManagedPostgresqlImportFormat | (string & {})): any {
    return value;
  },
};
