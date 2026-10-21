// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * CRD status summary for a single `TrinoCatalog`, as returned by
 * `GET /api/v1/data-docks/{data_dock_id}/catalogs`.
 *
 * Carries the connector `kind` and the current operator reconcile `phase`
 * that the Trino metadata endpoint (`/catalog`) does not expose, letting the
 * SQL Engine Catalogs UI show type + status badges.
 */
export interface DataDockCatalogInfo {
  /**
   * Connector kind as a lowercase string (e.g. `"iceberg"`, `"tpch"`).
   * Derived from `spec.type` via [`TrinoCatalogType`]'s `Display` impl.
   */
  kind: string;
  /** Human-readable operator message (`status.message`), or `null`. */
  message?: string | null | undefined;
  /** Catalog name (`spec.name` on the `TrinoCatalog` CR). */
  name: string;
  /**
   * Current reconcile phase (`status.phase`), or `null` if the operator
   * has not yet written a status (CR just applied, no reconcile yet).
   */
  phase?: string | null | undefined;
}

/** Converts `DataDockCatalogInfo` values from (`parse`) and to (`serialize`) their JSON form. */
export const DataDockCatalogInfoSerializer = {
  parse(json: any, path = "$"): DataDockCatalogInfo {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind", "message", "name", "phase"]),
      kind: decodeString(json["kind"], path, "kind"),
      message:
        json["message"] != null
          ? decodeString(json["message"], path, "message")
          : json["message"],
      name: decodeString(json["name"], path, "name"),
      phase:
        json["phase"] != null
          ? decodeString(json["phase"], path, "phase")
          : json["phase"],
    };
  },

  serialize(value: DataDockCatalogInfo): any {
    return {
      ...extraProperties(value, ["kind", "message", "name", "phase"]),
      kind: value.kind,
      message: value.message,
      name: value.name,
      phase: value.phase,
    };
  },
};
