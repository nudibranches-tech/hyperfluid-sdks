// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreatePostgresqlDataContainerRequestBody {
    pub data_dock_id: uuid::Uuid,

    /// Managed PostgreSQL user whose credentials back the catalog. Must be a
    /// read-only (`viewer`) user of a DBaaS cluster in the same organization
    /// — the console derives the connection secret from the user's CRD
    /// status, so arbitrary secrets can no longer be linked.
    pub managed_postgresql_user_id: uuid::Uuid,

    /// Trino catalog name.
    pub name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreatePostgresqlDataContainerRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        data_dock_id: uuid::Uuid,
        managed_postgresql_user_id: uuid::Uuid,
        name: impl Into<String>,
    ) -> Self {
        Self {
            data_dock_id,
            managed_postgresql_user_id,
            name: name.into(),
            extra: serde_json::Map::new(),
        }
    }
}
