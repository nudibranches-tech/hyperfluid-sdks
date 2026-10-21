// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type PermissionLevel, PermissionLevelSerializer } from "./permissionLevel.js";

export interface CreateAirflowConnectionRequest {
  /** Name of the `HFBucket` to connect to, for a bucket connection. */
  bucketRef?: string | null | undefined;
  /**
   * The Trino catalog every session on the connection opens against.
   * REQUIRED with `trino_ref`, and refused with either other target.
   *
   * The session **default** for unqualified table names, and not a scope:
   * OPA decides every statement against the catalog of the table being
   * touched, so a DAG that writes `other_catalog.schema.table` in full
   * reaches it, bounded by the grants the environment's service account
   * already holds. Two connections on one dock naming different catalogs
   * therefore carry identical authority — this field is ergonomics, not
   * isolation.
   *
   * Required rather than defaulted because `TrinoHook` falls back to
   * `catalog="hive"`, which exists on no Hyperfluid dock: a row without one
   * aims every query at something that is not there. The platform cannot
   * pick for the user either — a dock carries as many catalogs as the harbor
   * has data containers.
   *
   * The charset is the CRD's own (`^[A-Za-z0-9_-]{1,63}$`) because the value
   * leaves as the `X-Trino-Catalog` header, and it is answered here with a
   * `400` rather than deferred to the Kubernetes API server: a `catalog`
   * the CEL rule refuses — `hive.default`, say, which is what a caller
   * reaching for `catalog.schema` writes first — comes back as a field
   * error naming the rule instead of an opaque failure.
   */
  catalog?: string | null | undefined;
  connId: string;
  /**
   * Name of the `ManagedPostgreSQL` to connect to, for a Postgres
   * connection. Exactly one of this, `bucket_ref` and `trino_ref` is given,
   * and which one it is decides the connection's type.
   */
  managedPostgresqlRef?: string | null | undefined;
  permissionLevel?: PermissionLevel | null | undefined;
  /**
   * Name of the Trino `DataDock` to connect to, for a Trino connection.
   * Requires `catalog` beside it.
   */
  trinoRef?: string | null | undefined;
}

/** Converts `CreateAirflowConnectionRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateAirflowConnectionRequestSerializer = {
  parse(json: any, path = "$"): CreateAirflowConnectionRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "bucket_ref",
        "catalog",
        "conn_id",
        "managed_postgresql_ref",
        "permission_level",
        "trino_ref",
      ]),
      bucketRef:
        json["bucket_ref"] != null
          ? decodeString(json["bucket_ref"], path, "bucket_ref")
          : json["bucket_ref"],
      catalog:
        json["catalog"] != null
          ? decodeString(json["catalog"], path, "catalog")
          : json["catalog"],
      connId: decodeString(json["conn_id"], path, "conn_id"),
      managedPostgresqlRef:
        json["managed_postgresql_ref"] != null
          ? decodeString(json["managed_postgresql_ref"], path, "managed_postgresql_ref")
          : json["managed_postgresql_ref"],
      permissionLevel:
        json["permission_level"] != null
          ? PermissionLevelSerializer.parse(
              json["permission_level"],
              decodePath(path, "permission_level")
            )
          : json["permission_level"],
      trinoRef:
        json["trino_ref"] != null
          ? decodeString(json["trino_ref"], path, "trino_ref")
          : json["trino_ref"],
    };
  },

  serialize(value: CreateAirflowConnectionRequest): any {
    return {
      ...extraProperties(value, [
        "bucketRef",
        "catalog",
        "connId",
        "managedPostgresqlRef",
        "permissionLevel",
        "trinoRef",
      ]),
      bucket_ref: value.bucketRef,
      catalog: value.catalog,
      conn_id: value.connId,
      managed_postgresql_ref: value.managedPostgresqlRef,
      permission_level:
        value.permissionLevel != null
          ? PermissionLevelSerializer.serialize(value.permissionLevel)
          : value.permissionLevel,
      trino_ref: value.trinoRef,
    };
  },
};
