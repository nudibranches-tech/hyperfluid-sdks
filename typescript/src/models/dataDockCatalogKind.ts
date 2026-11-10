// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Connector kind — the non-blocking management-UI-facing catalog variants.
 *
 * A `Postgresql` catalog takes exactly one credential source:
 *
 * * `managed_postgresql_user_id` — a Hyperfluid-managed database. Only a
 *   synced, read-only (`viewer`) user may back it, the same contract the
 *   legacy `POST /data-containers/postgresql` endpoint enforces (see
 *   `resolve_viewer_backed_secret`).
 * * `connection_secret_name` — a database Hyperfluid does not operate,
 *   reached with a credential bundle the user supplied.
 *
 * Every other bundle-configured connector takes `connection_secret_name`
 * only. In every case the CR carries a secret *reference*; the operator
 * resolves live credentials at reconcile time.
 */
export const DataDockCatalogKind = {
  Iceberg: "Iceberg",
  Clickhouse: "Clickhouse",
  Mariadb: "Mariadb",
  Mysql: "Mysql",
  Postgresql: "Postgresql",
  Tpch: "Tpch",
  Tpcds: "Tpcds",
  Faker: "Faker",
} as const;
export type DataDockCatalogKind =
  (typeof DataDockCatalogKind)[keyof typeof DataDockCatalogKind];

/** Converts `DataDockCatalogKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const DataDockCatalogKindSerializer = {
  parse(json: any, path = "$"): DataDockCatalogKind {
    return decodeString(json, path) as DataDockCatalogKind;
  },

  serialize(value: DataDockCatalogKind | (string & {})): any {
    return value;
  },
};
