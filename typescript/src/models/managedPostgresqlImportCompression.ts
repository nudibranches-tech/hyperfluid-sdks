// this file is @generated
import { decodeString } from "../decode.js";
/** Compression wrapped around the dump. Absent means `none`. */
export const ManagedPostgresqlImportCompression = {
  None: "none",
  Gzip: "gzip",
} as const;
export type ManagedPostgresqlImportCompression =
  (typeof ManagedPostgresqlImportCompression)[keyof typeof ManagedPostgresqlImportCompression];

/** Converts `ManagedPostgresqlImportCompression` values from (`parse`) and to (`serialize`) their JSON form. */
export const ManagedPostgresqlImportCompressionSerializer = {
  parse(json: any, path = "$"): ManagedPostgresqlImportCompression {
    return decodeString(json, path) as ManagedPostgresqlImportCompression;
  },

  serialize(value: ManagedPostgresqlImportCompression | (string & {})): any {
    return value;
  },
};
