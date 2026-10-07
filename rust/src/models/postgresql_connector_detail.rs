// this file is @generated
use serde::{Deserialize, Serialize};

/// Detail view of a PostgreSQL connector with the linked DBaaS context
/// resolved (cluster + user), as served to the catalog detail page.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct PostgresqlConnectorDetail {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub cluster_id: Option<uuid::Uuid>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub cluster_name: Option<String>,

    pub data_dock_id: uuid::Uuid,

    pub id: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub managed_postgresql_user_id: Option<uuid::Uuid>,

    pub name: String,

    /// Permission level of the linked user (always `viewer` for non-legacy rows).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub permission_level: Option<String>,

    pub secret_name: String,

    /// Username of the linked managed PostgreSQL user.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub username: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PostgresqlConnectorDetail {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        data_dock_id: uuid::Uuid,
        id: uuid::Uuid,
        name: impl Into<String>,
        secret_name: impl Into<String>,
    ) -> Self {
        Self {
            cluster_id: None,
            cluster_name: None,
            data_dock_id,
            id,
            managed_postgresql_user_id: None,
            name: name.into(),
            permission_level: None,
            secret_name: secret_name.into(),
            username: None,
            extra: serde_json::Map::new(),
        }
    }
}
