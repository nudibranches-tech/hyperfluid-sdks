// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/**
 * A migration file of the product's repository (`migrations/<YYYYMMDDHHMMSS>_<what>.sql`), as the
 * app applies it: by name order.
 */
export interface MigrationFile {
  /** The file name, what the app records in `schema_migrations`. */
  name: string;
  /** From the repository root. */
  path: string;
  sql: string;
  /** The tables it creates, alters or drops, each once, in order. */
  tables: string[];
}

/** Converts `MigrationFile` values from (`parse`) and to (`serialize`) their JSON form. */
export const MigrationFileSerializer = {
  parse(json: any, path = "$"): MigrationFile {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["name", "path", "sql", "tables"]),
      name: decodeString(json["name"], path, "name"),
      path: decodeString(json["path"], path, "path"),
      sql: decodeString(json["sql"], path, "sql"),
      tables: decodeList(
        json["tables"],
        path,
        "tables",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
    };
  },

  serialize(value: MigrationFile): any {
    return {
      ...extraProperties(value, ["name", "path", "sql", "tables"]),
      name: value.name,
      path: value.path,
      sql: value.sql,
      tables: value.tables,
    };
  },
};
