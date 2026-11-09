// this file is @generated
import { decodeString } from "../decode.js";

export const Engine = {
  Postgresql: "postgresql",
  Postgis: "postgis",
  Timescaledb: "timescaledb",
} as const;
export type Engine = (typeof Engine)[keyof typeof Engine];

/** Converts `Engine` values from (`parse`) and to (`serialize`) their JSON form. */
export const EngineSerializer = {
  parse(json: any, path = "$"): Engine {
    return decodeString(json, path) as Engine;
  },

  serialize(value: Engine | (string & {})): any {
    return value;
  },
};
