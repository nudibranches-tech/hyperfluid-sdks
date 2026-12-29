// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type CatalogIntrospectionFailure,
  CatalogIntrospectionFailureSerializer,
} from "./catalogIntrospectionFailure.js";
import { type TrinoCatalog, TrinoCatalogSerializer } from "./trinoCatalog.js";

export interface TrinoMetadata {
  catalogs: TrinoCatalog[];
  /** The catalogs that could not be introspected, and why. */
  failedCatalogs?: CatalogIntrospectionFailure[] | undefined;
}

/** Converts `TrinoMetadata` values from (`parse`) and to (`serialize`) their JSON form. */
export const TrinoMetadataSerializer = {
  parse(json: any, path = "$"): TrinoMetadata {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["catalogs", "failed_catalogs"]),
      catalogs: decodeList(
        json["catalogs"],
        path,
        "catalogs",
        (item: any, p: string, i: number) =>
          TrinoCatalogSerializer.parse(item, decodePath(p, i))
      ),
      failedCatalogs:
        json["failed_catalogs"] != null
          ? decodeList(
              json["failed_catalogs"],
              path,
              "failed_catalogs",
              (item: any, p: string, i: number) =>
                CatalogIntrospectionFailureSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
    };
  },

  serialize(value: TrinoMetadata): any {
    return {
      ...extraProperties(value, ["catalogs", "failedCatalogs"]),
      catalogs: value.catalogs.map((item: any) => TrinoCatalogSerializer.serialize(item)),
      failed_catalogs:
        value.failedCatalogs != null
          ? value.failedCatalogs.map((item: any) =>
              CatalogIntrospectionFailureSerializer.serialize(item)
            )
          : undefined,
    };
  },
};
