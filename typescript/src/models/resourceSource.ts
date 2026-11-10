// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Whether a schema / table was declared via a Hyperfluid CRD
 * (`TrinoSchema`, `TrinoTable`) or materialized ad-hoc through Trino DDL.
 *
 * Lives here (domain layer) rather than in the HTTP DTO layer because
 * both domain models and HTTP responses carry this label.
 */
export const ResourceSource = {
  Crd: "crd",
  Adhoc: "adhoc",
} as const;
export type ResourceSource = (typeof ResourceSource)[keyof typeof ResourceSource];

/** Converts `ResourceSource` values from (`parse`) and to (`serialize`) their JSON form. */
export const ResourceSourceSerializer = {
  parse(json: any, path = "$"): ResourceSource {
    return decodeString(json, path) as ResourceSource;
  },

  serialize(value: ResourceSource | (string & {})): any {
    return value;
  },
};
