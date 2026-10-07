// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    data_dock_kind_external_response::DataDockKindExternalResponse,
    data_dock_status::DataDockStatus,
};

/// External API response — strips infra details (namespaces) from user-facing endpoints.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct DataDockExternalResponseData {
    pub connection_kind: DataDockKindExternalResponse,

    pub description: String,

    pub harbor_id: uuid::Uuid,

    pub host: String,

    pub id: uuid::Uuid,

    pub name: String,

    pub port: i32,

    pub refresh_interval: i32,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub refreshed_at: Option<chrono::DateTime<chrono::Utc>>,

    pub slug: String,

    pub status: DataDockStatus,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DataDockExternalResponseData {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        connection_kind: DataDockKindExternalResponse,
        description: impl Into<String>,
        harbor_id: uuid::Uuid,
        host: impl Into<String>,
        id: uuid::Uuid,
        name: impl Into<String>,
        port: i32,
        refresh_interval: i32,
        slug: impl Into<String>,
        status: DataDockStatus,
    ) -> Self {
        Self {
            connection_kind,
            description: description.into(),
            harbor_id,
            host: host.into(),
            id,
            name: name.into(),
            port,
            refresh_interval,
            refreshed_at: None,
            slug: slug.into(),
            status,
            extra: serde_json::Map::new(),
        }
    }
}
