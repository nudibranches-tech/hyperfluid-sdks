// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    data_dock_kind::DataDockKind, data_dock_status::DataDockStatus, trino_metadata::TrinoMetadata,
};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct DataDock {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub catalog: Option<TrinoMetadata>,

    pub description: String,

    pub harbor_id: uuid::Uuid,

    pub host: String,

    pub id: uuid::Uuid,

    /// internal_host and internal_port composes the address to reach the data dock from inside the cluster.
    /// This is mainly used for introspection
    #[serde(skip_serializing_if = "Option::is_none")]
    pub internal_host: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub internal_port: Option<i32>,

    pub kind: DataDockKind,

    /// JWT `sub` of the dock's maintenance service account — the identity
    /// Iceberg table maintenance authenticates as, and nothing else does.
    ///
    /// The `sub` rather than the client id because that is what Trino makes the
    /// principal, so it is what OPA matches on `input.context.identity.user`
    /// and what a resource-group selector on `user` can name. `None` until the
    /// operator has reconciled the dock since the identity was introduced.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub maintenance_identity_subject: Option<String>,

    pub name: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub opa_uri: Option<String>,

    /// JWT `sub` of the dock's `<dock>-trino-oauth-sa`, written by the operator.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub operator_identity_subject: Option<String>,

    /// This is i16 to match the sqlx type for port but this should never be negative (constraints are already in place in the db)
    pub port: i32,

    pub refresh_interval: i32,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub refreshed_at: Option<chrono::DateTime<chrono::Utc>>,

    pub service_account_id: String,

    pub service_account_secret: String,

    pub slug: String,

    pub status: DataDockStatus,

    /// token issuer endpoint is the url to get
    /// the token related to the service account
    pub token_issuer_endpoint: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DataDock {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        description: impl Into<String>,
        harbor_id: uuid::Uuid,
        host: impl Into<String>,
        id: uuid::Uuid,
        kind: DataDockKind,
        name: impl Into<String>,
        port: i32,
        refresh_interval: i32,
        service_account_id: impl Into<String>,
        service_account_secret: impl Into<String>,
        slug: impl Into<String>,
        status: DataDockStatus,
        token_issuer_endpoint: impl Into<String>,
    ) -> Self {
        Self {
            catalog: None,
            description: description.into(),
            harbor_id,
            host: host.into(),
            id,
            internal_host: None,
            internal_port: None,
            kind,
            maintenance_identity_subject: None,
            name: name.into(),
            opa_uri: None,
            operator_identity_subject: None,
            port,
            refresh_interval,
            refreshed_at: None,
            service_account_id: service_account_id.into(),
            service_account_secret: service_account_secret.into(),
            slug: slug.into(),
            status,
            token_issuer_endpoint: token_issuer_endpoint.into(),
            extra: serde_json::Map::new(),
        }
    }
}
