// this file is @generated

/// Request body for `POST /api/v1/harbors/{harbor_id}/sql-engine/enable`.
///
/// Creates a TrinoInternal DataDock CRD and (optionally) a demo Iceberg
/// catalog + backing HFBucket in one declarative shot. Returns immediately;
/// the operator reconciles all three CRDs in dependency order without any
/// synchronous wait from the console.
#[derive(Clone, Debug, PartialEq)]
pub struct EnableSqlEngineRequest {
    /// Name of the HFBucket to create/reuse for the Iceberg warehouse
    /// (only used when `seed_demo_catalog = true`). Defaults to the
    /// environment's own `"<environment slug>-demo-iceberg"`, under the
    /// organization prefix on an `s3` zone.
    pub bucket_name: Option<Option<String>>,

    /// Name of the Iceberg catalog to create (only used when
    /// `seed_demo_catalog = true`). Defaults to `"demo_iceberg"`.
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
    pub expose_to_internet: Option<Option<bool>>,

    /// Display name for the Trino cluster.
    pub name: String,

    /// When true, also creates a demo HFBucket and an Iceberg TrinoCatalog
    /// with medallion scaffold enabled. Both are idempotent (409 = already
    /// exists is treated as success). Defaults to false.
    pub seed_demo_catalog: Option<bool>,

    /// K8s-safe slug (lowercase alphanumeric + hyphens). Used as the DataDock
    /// CRD name and as the `data_dock_ref` in the TrinoCatalog.
    pub slug: String,

    /// Volume backend (a `VolumeBackend` id, from
    /// `GET /organizations/{id}/volume-backends?product=Trino`) the cluster's
    /// Trino volume sits on. Absent, the platform resolves the default when
    /// the cluster is reconciled and nothing is stored in the DataDock spec.
    /// `403` when the backend is not granted to the environment, `422` when
    /// it is not ready or cannot serve a `ReadWriteOnce` filesystem volume.
    pub volume_backend: Option<Option<String>>,

    /// Number of Trino worker replicas. Clamped to ≥1. Defaults to 2.
    pub worker_replicas: Option<i32>,

    /// Properties this version of the SDK does not know, sent back as received.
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
            volume_backend: None,
            worker_replicas: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `bucket_name`.
    #[must_use]
    pub fn bucket_name(mut self, bucket_name: impl Into<String>) -> Self {
        self.bucket_name = Some(Some(bucket_name.into()));
        self
    }

    /// Sends `bucket_name` as `null`, clearing it.
    #[must_use]
    pub fn clear_bucket_name(mut self) -> Self {
        self.bucket_name = Some(None);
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
        self.expose_to_internet = Some(Some(expose_to_internet.into()));
        self
    }

    /// Sends `expose_to_internet` as `null`, clearing it.
    #[must_use]
    pub fn clear_expose_to_internet(mut self) -> Self {
        self.expose_to_internet = Some(None);
        self
    }

    /// Sets `seed_demo_catalog`.
    #[must_use]
    pub fn seed_demo_catalog(mut self, seed_demo_catalog: impl Into<bool>) -> Self {
        self.seed_demo_catalog = Some(seed_demo_catalog.into());
        self
    }

    /// Sets `volume_backend`.
    #[must_use]
    pub fn volume_backend(mut self, volume_backend: impl Into<String>) -> Self {
        self.volume_backend = Some(Some(volume_backend.into()));
        self
    }

    /// Sends `volume_backend` as `null`, clearing it.
    #[must_use]
    pub fn clear_volume_backend(mut self) -> Self {
        self.volume_backend = Some(None);
        self
    }

    /// Sets `worker_replicas`.
    #[must_use]
    pub fn worker_replicas(mut self, worker_replicas: impl Into<i32>) -> Self {
        self.worker_replicas = Some(worker_replicas.into());
        self
    }
}

impl crate::models::codec::Decode for EnableSqlEngineRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("bucket_name")?;
        let field_1 = fields.optional("catalog_name")?;
        let field_2 = fields.nullable("expose_to_internet")?;
        let field_3 = fields.required("name")?;
        let field_4 = fields.optional("seed_demo_catalog")?;
        let field_5 = fields.required("slug")?;
        let field_6 = fields.nullable("volume_backend")?;
        let field_7 = fields.optional("worker_replicas")?;
        let rest = fields.rest()?;
        Ok(Self {
            bucket_name: field_0,
            catalog_name: field_1,
            expose_to_internet: field_2,
            name: field_3,
            seed_demo_catalog: field_4,
            slug: field_5,
            volume_backend: field_6,
            worker_replicas: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for EnableSqlEngineRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "bucket_name", &self.bucket_name)?;
        crate::models::codec::put_some(out, "catalog_name", &self.catalog_name)?;
        crate::models::codec::put_some(out, "expose_to_internet", &self.expose_to_internet)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "seed_demo_catalog", &self.seed_demo_catalog)?;
        out.put("slug", &self.slug)?;
        crate::models::codec::put_some(out, "volume_backend", &self.volume_backend)?;
        crate::models::codec::put_some(out, "worker_replicas", &self.worker_replicas)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for EnableSqlEngineRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for EnableSqlEngineRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
