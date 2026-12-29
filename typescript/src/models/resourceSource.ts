// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Whether a schema or a table is declared on the platform (`Crd`) or was created directly in Trino
 * (`Adhoc`).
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
