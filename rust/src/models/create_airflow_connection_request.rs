// this file is @generated
use serde::{Deserialize, Serialize};

use super::permission_level::PermissionLevel;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateAirflowConnectionRequest {
    /// Name of the `HFBucket` to connect to, for a bucket connection.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub bucket_ref: Option<String>,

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
    #[serde(skip_serializing_if = "Option::is_none")]
    pub catalog: Option<String>,

    pub conn_id: String,

    /// Name of the `ManagedPostgreSQL` to connect to, for a Postgres
    /// connection. Exactly one of this, `bucket_ref` and `trino_ref` is given,
    /// and which one it is decides the connection's type.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub managed_postgresql_ref: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub permission_level: Option<PermissionLevel>,

    /// Name of the Trino `DataDock` to connect to, for a Trino connection.
    /// Requires `catalog` beside it.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub trino_ref: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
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
        self.bucket_ref = Some(bucket_ref.into());
        self
    }

    /// Sets `catalog`.
    #[must_use]
    pub fn catalog(mut self, catalog: impl Into<String>) -> Self {
        self.catalog = Some(catalog.into());
        self
    }

    /// Sets `managed_postgresql_ref`.
    #[must_use]
    pub fn managed_postgresql_ref(mut self, managed_postgresql_ref: impl Into<String>) -> Self {
        self.managed_postgresql_ref = Some(managed_postgresql_ref.into());
        self
    }

    /// Sets `permission_level`.
    #[must_use]
    pub fn permission_level(mut self, permission_level: impl Into<PermissionLevel>) -> Self {
        self.permission_level = Some(permission_level.into());
        self
    }

    /// Sets `trino_ref`.
    #[must_use]
    pub fn trino_ref(mut self, trino_ref: impl Into<String>) -> Self {
        self.trino_ref = Some(trino_ref.into());
        self
    }
}
