// this file is @generated
import { extraProperties } from "../json.js";
/**
 * Response for `POST /api/v1/harbors/{harbor_id}/sql-engine/enable`.
 *
 * Returned immediately after the CRDs are applied; the operator reconciles
 * asynchronously. `catalog_name` is `null` when `seed_demo_catalog` was
 * `false`.
 */
export interface EnableSqlEngineResponse {
  /**
   * Name of the Iceberg catalog CRD that was created, or `null` when
   * `seed_demo_catalog` was `false`.
   */
  catalogName?: string | null | undefined;
  /** Slug of the DataDock CRD that was created. */
  dataDockSlug: string;
}

/** Converts `EnableSqlEngineResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const EnableSqlEngineResponseSerializer = {
  parse(json: any): EnableSqlEngineResponse {
    return {
      ...extraProperties(json, ["catalog_name", "data_dock_slug"]),
      catalogName: json["catalog_name"],
      dataDockSlug: json["data_dock_slug"],
    };
  },

  serialize(value: EnableSqlEngineResponse): any {
    return {
      ...extraProperties(value, ["catalogName", "dataDockSlug"]),
      catalog_name: value.catalogName,
      data_dock_slug: value.dataDockSlug,
    };
  },
};
