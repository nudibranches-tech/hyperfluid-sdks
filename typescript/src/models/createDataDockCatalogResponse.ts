// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** Response for `POST /api/v1/data-docks/{data_dock_id}/catalogs`. */
export interface CreateDataDockCatalogResponse {
  /** Name of the catalog that was created. */
  catalogName: string;
  /** Slug of the DataDock that owns the catalog. */
  dataDockSlug: string;
}

/** Converts `CreateDataDockCatalogResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateDataDockCatalogResponseSerializer = {
  parse(json: any, path = "$"): CreateDataDockCatalogResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["catalog_name", "data_dock_slug"]),
      catalogName: decodeString(json["catalog_name"], path, "catalog_name"),
      dataDockSlug: decodeString(json["data_dock_slug"], path, "data_dock_slug"),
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
