// this file is @generated
import { extraProperties } from "../json.js";
/**
 * Response for `POST /api/v1/data-docks/{data_dock_id}/catalogs`.
 *
 * Returned immediately after the `TrinoCatalog` CRD is applied.
 */
export interface CreateDataDockCatalogResponse {
  /** Name of the `TrinoCatalog` CR that was created. */
  catalogName: string;
  /** Slug of the DataDock that owns the catalog. */
  dataDockSlug: string;
}

/** Converts `CreateDataDockCatalogResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateDataDockCatalogResponseSerializer = {
  parse(json: any): CreateDataDockCatalogResponse {
    return {
      ...extraProperties(json, ["catalog_name", "data_dock_slug"]),
      catalogName: json["catalog_name"],
      dataDockSlug: json["data_dock_slug"],
    };
  },

  serialize(value: CreateDataDockCatalogResponse): any {
    return {
      ...extraProperties(value, ["catalogName", "dataDockSlug"]),
      catalog_name: value.catalogName,
      data_dock_slug: value.dataDockSlug,
    };
  },
};
