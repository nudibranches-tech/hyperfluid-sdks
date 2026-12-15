// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type DatabaseEngine, DatabaseEngineSerializer } from "./databaseEngine.js";
import { type DbTable, DbTableSerializer } from "./dbTable.js";
import { type FactOrigin, FactOriginSerializer } from "./factOrigin.js";
/** Where a part keeps its data, with the tables its migrations create. */
export interface ArchDatabase {
  declaredIn: FactOrigin;
  engine: DatabaseEngine | (string & {});
  engineFrom: FactOrigin;
  id: string;
  /** The directory of its migrations, from the repository root. */
  migrationsDir?: string | null | undefined;
  /** `app.db`, or the resource's name. */
  name: string;
  part: string;
  /** The file of a SQLite database. */
  path?: string | null | undefined;
  tables: DbTable[];
  /** The volume it lives on. */
  volume?: string | null | undefined;
}

/** Converts `ArchDatabase` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArchDatabaseSerializer = {
  parse(json: any, path = "$"): ArchDatabase {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "declared_in",
        "engine",
        "engine_from",
        "id",
        "migrations_dir",
        "name",
        "part",
        "path",
        "tables",
        "volume",
      ]),
      declaredIn: FactOriginSerializer.parse(
        json["declared_in"],
        decodePath(path, "declared_in")
      ),
      engine: DatabaseEngineSerializer.parse(json["engine"], decodePath(path, "engine")),
      engineFrom: FactOriginSerializer.parse(
        json["engine_from"],
        decodePath(path, "engine_from")
      ),
      id: decodeString(json["id"], path, "id"),
      migrationsDir:
        json["migrations_dir"] != null
          ? decodeString(json["migrations_dir"], path, "migrations_dir")
          : json["migrations_dir"],
      name: decodeString(json["name"], path, "name"),
      part: decodeString(json["part"], path, "part"),
      path:
        json["path"] != null ? decodeString(json["path"], path, "path") : json["path"],
      tables: decodeList(
        json["tables"],
        path,
        "tables",
        (item: any, p: string, i: number) =>
          DbTableSerializer.parse(item, decodePath(p, i))
      ),
      volume:
        json["volume"] != null
          ? decodeString(json["volume"], path, "volume")
          : json["volume"],
    };
  },

  serialize(value: ArchDatabase): any {
    return {
      ...extraProperties(value, [
        "declaredIn",
        "engine",
        "engineFrom",
        "id",
        "migrationsDir",
        "name",
        "part",
        "path",
        "tables",
        "volume",
      ]),
      declared_in: FactOriginSerializer.serialize(value.declaredIn),
      engine: DatabaseEngineSerializer.serialize(value.engine),
      engine_from: FactOriginSerializer.serialize(value.engineFrom),
      id: value.id,
      migrations_dir: value.migrationsDir,
      name: value.name,
      part: value.part,
      path: value.path,
      tables: value.tables.map((item: any) => DbTableSerializer.serialize(item)),
      volume: value.volume,
    };
  },
};
