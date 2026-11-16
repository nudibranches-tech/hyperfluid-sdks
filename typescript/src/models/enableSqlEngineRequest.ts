// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject, decodeString } from "../decode.js";
/**
 * Request body for `POST /api/v1/harbors/{harbor_id}/sql-engine/enable`.
 *
 * Creates a TrinoInternal DataDock CRD and (optionally) a demo Iceberg
 * catalog + backing HFBucket in one declarative shot. Returns immediately;
 * the operator reconciles all three CRDs in dependency order without any
 * synchronous wait from the console.
 */
export interface EnableSqlEngineRequest {
  /**
   * Name of the HFBucket to create/reuse for the Iceberg warehouse
   * (only used when `seed_demo_catalog = true`). Defaults to the
   * environment's own `"<environment slug>-demo-iceberg"`, under the
   * organization prefix on an `s3` zone.
   */
  bucketName?: string | null | undefined;
  /**
   * Name of the Iceberg catalog to create (only used when
   * `seed_demo_catalog = true`). Defaults to `"demo_iceberg"`.
   */
  catalogName?: string | undefined;
  /**
   * Whether the operator publishes an internet-facing Ingress in front of
   * the new cluster's Trino coordinator.
   *
   * Absent (the default) leaves `spec.config.expose_to_internet` out of the
   * DataDock CR entirely, so the operator resolves the platform default —
   * exposed — at reconcile time and the resolved value is never frozen into
   * the spec (CLAUDE.md). `false` creates the cluster private: Trino is
   * reachable in-cluster only (Bifrost, Petite Requête, pipelines), with no
   * public route ever published, which is why this belongs on the create
   * call rather than a follow-up `PUT .../internet-exposure` that would race
   * the first reconcile. Flippable afterwards from that same endpoint.
   */
  exposeToInternet?: boolean | null | undefined;
  /** Display name for the Trino cluster. */
  name: string;
  /**
   * When true, also creates a demo HFBucket and an Iceberg TrinoCatalog
   * with medallion scaffold enabled. Both are idempotent (409 = already
   * exists is treated as success). Defaults to false.
   */
  seedDemoCatalog?: boolean | undefined;
  /**
   * K8s-safe slug (lowercase alphanumeric + hyphens). Used as the DataDock
   * CRD name and as the `data_dock_ref` in the TrinoCatalog.
   */
  slug: string;
  /**
   * Volume backend (a `VolumeBackend` id, from
   * `GET /organizations/{id}/volume-backends?product=Trino`) the cluster's
   * Trino volume sits on. Absent, the platform resolves the default when
   * the cluster is reconciled and nothing is stored in the DataDock spec.
   * `403` when the backend is not granted to the environment, `422` when
   * it is not ready or cannot serve a `ReadWriteOnce` filesystem volume.
   */
  volumeBackend?: string | null | undefined;
  /** Number of Trino worker replicas. Clamped to ≥1. Defaults to 2. */
  workerReplicas?: number | undefined;
}

/** Converts `EnableSqlEngineRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const EnableSqlEngineRequestSerializer = {
  parse(json: any, path = "$"): EnableSqlEngineRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "bucket_name",
        "catalog_name",
        "expose_to_internet",
        "name",
        "seed_demo_catalog",
        "slug",
        "volume_backend",
        "worker_replicas",
      ]),
      bucketName:
        json["bucket_name"] != null
          ? decodeString(json["bucket_name"], path, "bucket_name")
          : json["bucket_name"],
      catalogName:
        json["catalog_name"] != null
          ? decodeString(json["catalog_name"], path, "catalog_name")
          : undefined,
      exposeToInternet:
        json["expose_to_internet"] != null
          ? decodeBoolean(json["expose_to_internet"], path, "expose_to_internet")
          : json["expose_to_internet"],
      name: decodeString(json["name"], path, "name"),
      seedDemoCatalog:
        json["seed_demo_catalog"] != null
          ? decodeBoolean(json["seed_demo_catalog"], path, "seed_demo_catalog")
          : undefined,
      slug: decodeString(json["slug"], path, "slug"),
      volumeBackend:
        json["volume_backend"] != null
          ? decodeString(json["volume_backend"], path, "volume_backend")
          : json["volume_backend"],
      workerReplicas:
        json["worker_replicas"] != null
          ? decodeInteger(json["worker_replicas"], path, "worker_replicas")
          : undefined,
    };
  },

  serialize(value: EnableSqlEngineRequest): any {
    return {
      ...extraProperties(value, [
        "bucketName",
        "catalogName",
        "exposeToInternet",
        "name",
        "seedDemoCatalog",
        "slug",
        "volumeBackend",
        "workerReplicas",
      ]),
      bucket_name: value.bucketName,
      catalog_name: value.catalogName,
      expose_to_internet: value.exposeToInternet,
      name: value.name,
      seed_demo_catalog: value.seedDemoCatalog,
      slug: value.slug,
      volume_backend: value.volumeBackend,
      worker_replicas: value.workerReplicas,
    };
  },
};
