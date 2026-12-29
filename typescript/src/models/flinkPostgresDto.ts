// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** A database and user of a managed PostgreSQL instance of the same harbor. */
export interface FlinkPostgresDto {
  databaseName: string;
  managedPostgresqlId: string;
  userId: string;
}

/** Converts `FlinkPostgresDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const FlinkPostgresDtoSerializer = {
  parse(json: any, path = "$"): FlinkPostgresDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["database_name", "managed_postgresql_id", "user_id"]),
      databaseName: decodeString(json["database_name"], path, "database_name"),
      managedPostgresqlId: decodeString(
        json["managed_postgresql_id"],
        path,
        "managed_postgresql_id"
      ),
      userId: decodeString(json["user_id"], path, "user_id"),
    };
  },

  serialize(value: FlinkPostgresDto): any {
    return {
      ...extraProperties(value, ["databaseName", "managedPostgresqlId", "userId"]),
      database_name: value.databaseName,
      managed_postgresql_id: value.managedPostgresqlId,
      user_id: value.userId,
    };
  },
};
