// this file is @generated
import { decodeString } from "../decode.js";
/** Bifrost protocol path (ADR-0022 event contract `protocol` field). */
export const BifrostProtocol = {
  Pgwire: "pgwire",
  Sql: "sql",
  Graphql: "graphql",
  Openapi: "openapi",
  Vector: "vector",
  Fts: "fts",
} as const;
export type BifrostProtocol = (typeof BifrostProtocol)[keyof typeof BifrostProtocol];

/** Converts `BifrostProtocol` values from (`parse`) and to (`serialize`) their JSON form. */
export const BifrostProtocolSerializer = {
  parse(json: any, path = "$"): BifrostProtocol {
    return decodeString(json, path) as BifrostProtocol;
  },

  serialize(value: BifrostProtocol | (string & {})): any {
    return value;
  },
};
