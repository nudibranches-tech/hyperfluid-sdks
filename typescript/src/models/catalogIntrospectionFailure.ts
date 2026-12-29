// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type CatalogFailureKind,
  CatalogFailureKindSerializer,
} from "./catalogFailureKind.js";
/** One catalog that did not answer, and the reason it did not. */
export interface CatalogIntrospectionFailure {
  catalogName: string;
  /** Explanation of the failure, with the remedy when there is one. The code is in `kind`. */
  error: string;
  kind: CatalogFailureKind | (string & {});
}

/** Converts `CatalogIntrospectionFailure` values from (`parse`) and to (`serialize`) their JSON form. */
export const CatalogIntrospectionFailureSerializer = {
  parse(json: any, path = "$"): CatalogIntrospectionFailure {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["catalog_name", "error", "kind"]),
      catalogName: decodeString(json["catalog_name"], path, "catalog_name"),
      error: decodeString(json["error"], path, "error"),
      kind: CatalogFailureKindSerializer.parse(json["kind"], decodePath(path, "kind")),
    };
  },

  serialize(value: CatalogIntrospectionFailure): any {
    return {
      ...extraProperties(value, ["catalogName", "error", "kind"]),
      catalog_name: value.catalogName,
      error: value.error,
      kind: CatalogFailureKindSerializer.serialize(value.kind),
    };
  },
};
