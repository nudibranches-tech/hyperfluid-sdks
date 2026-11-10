// this file is @generated
use super::permission_level::PermissionLevel;

#[derive(Clone, Debug, PartialEq)]
pub struct CreateAirflowConnectionRequest {
    /// Name of the `HFBucket` to connect to, for a bucket connection.
    pub bucket_ref: Option<Option<String>>,

    /// The Trino catalog every session on the connection opens against.
    /// REQUIRED with `trino_ref`, and refused with either other target.
    ///
    /// The session **default** for unqualified table names, and not a scope:
    /// OPA decides every statement against the catalog of the table being
    /// touched, so a DAG that writes `other_catalog.schema.table` in full
    /// reaches it, bounded by the grants the environment's service account
    /// already holds. Two connections on one dock naming different catalogs
    /// therefore carry identical authority — this field is ergonomics, not
    /// isolation.
    ///
    /// Required rather than defaulted because `TrinoHook` falls back to
    /// `catalog="hive"`, which exists on no Hyperfluid dock: a row without one
    /// aims every query at something that is not there. The platform cannot
    /// pick for the user either — a dock carries as many catalogs as the harbor
    /// has data containers.
    ///
    /// The charset is the CRD's own (`^[A-Za-z0-9_-]{1,63}$`) because the value
    /// leaves as the `X-Trino-Catalog` header, and it is answered here with a
    /// `400` rather than deferred to the Kubernetes API server: a `catalog`
    /// the CEL rule refuses — `hive.default`, say, which is what a caller
    /// reaching for `catalog.schema` writes first — comes back as a field
    /// error naming the rule instead of an opaque failure.
    pub catalog: Option<Option<String>>,

    pub conn_id: String,

    /// Name of the `ManagedPostgreSQL` to connect to, for a Postgres
    /// connection. Exactly one of this, `bucket_ref` and `trino_ref` is given,
    /// and which one it is decides the connection's type.
    pub managed_postgresql_ref: Option<Option<String>>,

    pub permission_level: Option<Option<PermissionLevel>>,

    /// Name of the Trino `DataDock` to connect to, for a Trino connection.
    /// Requires `catalog` beside it.
    pub trino_ref: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateAirflowConnectionRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(conn_id: impl Into<String>) -> Self {
        Self {
            bucket_ref: None,
            catalog: None,
            conn_id: conn_id.into(),
            managed_postgresql_ref: None,
            permission_level: None,
            trino_ref: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `bucket_ref`.
    #[must_use]
    pub fn bucket_ref(mut self, bucket_ref: impl Into<String>) -> Self {
        self.bucket_ref = Some(Some(bucket_ref.into()));
        self
    }

    /// Sends `bucket_ref` as `null`, clearing it.
    #[must_use]
    pub fn clear_bucket_ref(mut self) -> Self {
        self.bucket_ref = Some(None);
        self
    }

    /// Sets `catalog`.
    #[must_use]
    pub fn catalog(mut self, catalog: impl Into<String>) -> Self {
        self.catalog = Some(Some(catalog.into()));
        self
    }

    /// Sends `catalog` as `null`, clearing it.
    #[must_use]
    pub fn clear_catalog(mut self) -> Self {
        self.catalog = Some(None);
        self
    }

    /// Sets `managed_postgresql_ref`.
    #[must_use]
    pub fn managed_postgresql_ref(mut self, managed_postgresql_ref: impl Into<String>) -> Self {
        self.managed_postgresql_ref = Some(Some(managed_postgresql_ref.into()));
        self
    }

    /// Sends `managed_postgresql_ref` as `null`, clearing it.
    #[must_use]
    pub fn clear_managed_postgresql_ref(mut self) -> Self {
        self.managed_postgresql_ref = Some(None);
        self
    }

    /// Sets `permission_level`.
    #[must_use]
    pub fn permission_level(mut self, permission_level: impl Into<PermissionLevel>) -> Self {
        self.permission_level = Some(Some(permission_level.into()));
        self
    }

    /// Sends `permission_level` as `null`, clearing it.
    #[must_use]
    pub fn clear_permission_level(mut self) -> Self {
        self.permission_level = Some(None);
        self
    }

    /// Sets `trino_ref`.
    #[must_use]
    pub fn trino_ref(mut self, trino_ref: impl Into<String>) -> Self {
        self.trino_ref = Some(Some(trino_ref.into()));
        self
    }

    /// Sends `trino_ref` as `null`, clearing it.
    #[must_use]
    pub fn clear_trino_ref(mut self) -> Self {
        self.trino_ref = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CreateAirflowConnectionRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("bucket_ref")?;
        let field_1 = fields.nullable("catalog")?;
        let field_2 = fields.required("conn_id")?;
        let field_3 = fields.nullable("managed_postgresql_ref")?;
        let field_4 = fields.nullable("permission_level")?;
        let field_5 = fields.nullable("trino_ref")?;
        let rest = fields.rest()?;
        Ok(Self {
            bucket_ref: field_0,
            catalog: field_1,
            conn_id: field_2,
            managed_postgresql_ref: field_3,
            permission_level: field_4,
            trino_ref: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateAirflowConnectionRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "bucket_ref", &self.bucket_ref)?;
        crate::models::codec::put_some(out, "catalog", &self.catalog)?;
        out.put("conn_id", &self.conn_id)?;
        crate::models::codec::put_some(
            out,
            "managed_postgresql_ref",
            &self.managed_postgresql_ref,
        )?;
        crate::models::codec::put_some(out, "permission_level", &self.permission_level)?;
        crate::models::codec::put_some(out, "trino_ref", &self.trino_ref)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateAirflowConnectionRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateAirflowConnectionRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
