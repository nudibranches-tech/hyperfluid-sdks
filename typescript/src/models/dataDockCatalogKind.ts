// this file is @generated
import { decodeString } from "../decode.js";
/** Connector kind — the non-blocking management-UI-facing catalog variants. */
export const DataDockCatalogKind = {
  Iceberg: "Iceberg",
  Clickhouse: "Clickhouse",
  Mariadb: "Mariadb",
  Mysql: "Mysql",
  Postgresql: "Postgresql",
  Sqlserver: "Sqlserver",
  Singlestore: "Singlestore",
  Opensearch: "Opensearch",
  Cassandra: "Cassandra",
  Bigquery: "Bigquery",
  Redshift: "Redshift",
  Exasol: "Exasol",
  Druid: "Druid",
  Elasticsearch: "Elasticsearch",
  Mongodb: "Mongodb",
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
