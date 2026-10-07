// this file is @generated
import { extraProperties } from "../json.js";
import {
  type CatalogIntrospectionFailure,
  CatalogIntrospectionFailureSerializer,
} from "./catalogIntrospectionFailure.js";
import { type TrinoCatalog, TrinoCatalogSerializer } from "./trinoCatalog.js";

export interface TrinoMetadata {
  catalogs: TrinoCatalog[];
  /**
   * The catalogs that could not be introspected, and why.
   *
   * Introspection is one query per catalog and one catalog is one external
   * system, so a single unreachable connector used to fail the entire call
   * and leave the schema browser with nothing (#4331). Failures land here
   * instead: every catalog that answered is still returned, and the ones
   * that did not are *named* rather than silently absent — a catalog missing
   * from `catalogs` with nothing in this list genuinely has no content.
   */
  failedCatalogs?: CatalogIntrospectionFailure[] | undefined;
}

/** Converts `TrinoMetadata` values from (`parse`) and to (`serialize`) their JSON form. */
export const TrinoMetadataSerializer = {
  parse(json: any): TrinoMetadata {
    return {
      ...extraProperties(json, ["catalogs", "failed_catalogs"]),
      catalogs: json["catalogs"].map((item: any) => TrinoCatalogSerializer.parse(item)),
      failedCatalogs:
        json["failed_catalogs"] != null
          ? json["failed_catalogs"].map((item: any) =>
              CatalogIntrospectionFailureSerializer.parse(item)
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
