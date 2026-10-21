// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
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
  /**
   * ADR-0048 D6/P10: set when the demo bucket name is already taken by a
   * DIFFERENT (harbor, zone) — the slug of the harbor that actually owns
   * it. The demo catalog is skipped (no catalog, best-effort), but the
   * `/enable` call itself still succeeds. `null` on a clean create, or on
   * an idempotent re-run of this harbor's own `default`-zone demo bucket.
   */
  demoBucketConflict?: string | null | undefined;
}

/** Converts `EnableSqlEngineResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const EnableSqlEngineResponseSerializer = {
  parse(json: any, path = "$"): EnableSqlEngineResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "catalog_name",
        "data_dock_slug",
        "demo_bucket_conflict",
      ]),
      catalogName:
        json["catalog_name"] != null
          ? decodeString(json["catalog_name"], path, "catalog_name")
          : json["catalog_name"],
      dataDockSlug: decodeString(json["data_dock_slug"], path, "data_dock_slug"),
      demoBucketConflict:
        json["demo_bucket_conflict"] != null
          ? decodeString(json["demo_bucket_conflict"], path, "demo_bucket_conflict")
          : json["demo_bucket_conflict"],
    };
  },

  serialize(value: EnableSqlEngineResponse): any {
    return {
      ...extraProperties(value, ["catalogName", "dataDockSlug", "demoBucketConflict"]),
      catalog_name: value.catalogName,
      data_dock_slug: value.dataDockSlug,
      demo_bucket_conflict: value.demoBucketConflict,
    };
  },
};
