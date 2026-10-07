// this file is @generated
/** Compression wrapped around the dump. Absent means `none`. */
export const ManagedPostgresqlImportCompression = {
  None: "none",
  Gzip: "gzip",
} as const;
export type ManagedPostgresqlImportCompression =
  | (typeof ManagedPostgresqlImportCompression)[keyof typeof ManagedPostgresqlImportCompression]
  | (string & {});

/** Converts `ManagedPostgresqlImportCompression` values from (`parse`) and to (`serialize`) their JSON form. */
export const ManagedPostgresqlImportCompressionSerializer = {
  parse(json: any): ManagedPostgresqlImportCompression {
    return json;
  },

  serialize(value: ManagedPostgresqlImportCompression): any {
    return value;
  },
};
