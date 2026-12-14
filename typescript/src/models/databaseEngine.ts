// this file is @generated
import { decodeString } from "../decode.js";

export const DatabaseEngine = {
  Sqlite: "sqlite",
  Postgres: "postgres",
} as const;
export type DatabaseEngine = (typeof DatabaseEngine)[keyof typeof DatabaseEngine];

/** Converts `DatabaseEngine` values from (`parse`) and to (`serialize`) their JSON form. */
export const DatabaseEngineSerializer = {
  parse(json: any, path = "$"): DatabaseEngine {
    return decodeString(json, path) as DatabaseEngine;
  },

  serialize(value: DatabaseEngine | (string & {})): any {
    return value;
  },
};
