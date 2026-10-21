// this file is @generated
use serde::{Deserialize, Serialize};

/// Request body for `POST /api/v1/harbors/{harbor_id}/sql-engine/enable`.
///
/// Creates a TrinoInternal DataDock CRD and (optionally) a demo Iceberg
/// catalog + backing HFBucket in one declarative shot. Returns immediately;
/// the operator reconciles all three CRDs in dependency order without any
/// synchronous wait from the console.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct EnableSqlEngineRequest {
    /// Name of the HFBucket to create/reuse for the Iceberg warehouse
    /// (only used when `seed_demo_catalog = true`). Defaults to
    /// `"demo-iceberg"`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub bucket_name: Option<String>,

    /// Name of the Iceberg catalog to create (only used when
    /// `seed_demo_catalog = true`). Defaults to `"demo_iceberg"`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub catalog_name: Option<String>,

    /// Whether the operator publishes an internet-facing Ingress in front of
    /// the new cluster's Trino coordinator.
    ///
    /// Absent (the default) leaves `spec.config.expose_to_internet` out of the
    /// DataDock CR entirely, so the operator resolves the platform default —
    /// exposed — at reconcile time and the resolved value is never frozen into
    /// the spec (CLAUDE.md). `false` creates the cluster private: Trino is
    /// reachable in-cluster only (Bifrost, Petite Requête, pipelines), with no
    /// public route ever published, which is why this belongs on the create
    /// call rather than a follow-up `PUT .../internet-exposure` that would race
    /// the first reconcile. Flippable afterwards from that same endpoint.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub expose_to_internet: Option<bool>,

    /// Display name for the Trino cluster.
    pub name: String,

    /// When true, also creates a demo HFBucket and an Iceberg TrinoCatalog
    /// with medallion scaffold enabled. Both are idempotent (409 = already
    /// exists is treated as success). Defaults to false.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub seed_demo_catalog: Option<bool>,

    /// K8s-safe slug (lowercase alphanumeric + hyphens). Used as the DataDock
    /// CRD name and as the `data_dock_ref` in the TrinoCatalog.
    pub slug: String,

    /// Number of Trino worker replicas. Clamped to ≥1. Defaults to 2.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub worker_replicas: Option<i32>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EnableSqlEngineRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>, slug: impl Into<String>) -> Self {
        Self {
            bucket_name: None,
            catalog_name: None,
            expose_to_internet: None,
            name: name.into(),
            seed_demo_catalog: None,
            slug: slug.into(),
            worker_replicas: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `bucket_name`.
    #[must_use]
    pub fn bucket_name(mut self, bucket_name: impl Into<String>) -> Self {
        self.bucket_name = Some(bucket_name.into());
        self
    }

    /// Sets `catalog_name`.
    #[must_use]
    pub fn catalog_name(mut self, catalog_name: impl Into<String>) -> Self {
        self.catalog_name = Some(catalog_name.into());
        self
    }

    /// Sets `expose_to_internet`.
    #[must_use]
    pub fn expose_to_internet(mut self, expose_to_internet: impl Into<bool>) -> Self {
        self.expose_to_internet = Some(expose_to_internet.into());
        self
    }

    /// Sets `seed_demo_catalog`.
    #[must_use]
    pub fn seed_demo_catalog(mut self, seed_demo_catalog: impl Into<bool>) -> Self {
        self.seed_demo_catalog = Some(seed_demo_catalog.into());
        self
    }

    /// Sets `worker_replicas`.
    #[must_use]
    pub fn worker_replicas(mut self, worker_replicas: impl Into<i32>) -> Self {
        self.worker_replicas = Some(worker_replicas.into());
        self
    }
}
