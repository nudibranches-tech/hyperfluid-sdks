// this file is @generated
use serde::{Deserialize, Serialize};

/// Response for a context provider.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ContextProviderResponse {
    pub created_at: chrono::DateTime<chrono::Utc>,

    pub enabled: bool,

    pub id: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub last_sync_at: Option<chrono::DateTime<chrono::Utc>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub last_sync_error: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub last_sync_status: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub last_sync_user_count: Option<i32>,

    pub name: String,

    pub organization_id: uuid::Uuid,

    pub provider_type: String,

    pub sync_interval_seconds: i32,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ContextProviderResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        enabled: bool,
        id: uuid::Uuid,
        name: impl Into<String>,
        organization_id: uuid::Uuid,
        provider_type: impl Into<String>,
        sync_interval_seconds: i32,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            created_at,
            enabled,
            id,
            last_sync_at: None,
            last_sync_error: None,
            last_sync_status: None,
            last_sync_user_count: None,
            name: name.into(),
            organization_id,
            provider_type: provider_type.into(),
            sync_interval_seconds,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}
