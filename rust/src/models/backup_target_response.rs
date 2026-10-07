// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct BackupTargetResponse {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub access_key_secret_name: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub conditions: Option<serde_json::Value>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    pub destination_path: String,

    pub endpoint_url: String,

    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    pub insecure: bool,

    pub name: String,

    pub organization_id: uuid::Uuid,

    pub phase: String,

    /// Days of backups and WAL archives this target keeps before expiring them.
    pub retention_days: i32,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub secret_access_key_secret_name: Option<String>,

    pub slug: String,

    pub tags: Vec<String>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BackupTargetResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        destination_path: impl Into<String>,
        endpoint_url: impl Into<String>,
        harbor_id: uuid::Uuid,
        id: uuid::Uuid,
        insecure: bool,
        name: impl Into<String>,
        organization_id: uuid::Uuid,
        phase: impl Into<String>,
        retention_days: i32,
        slug: impl Into<String>,
        tags: Vec<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            access_key_secret_name: None,
            conditions: None,
            created_at,
            description: None,
            destination_path: destination_path.into(),
            endpoint_url: endpoint_url.into(),
            harbor_id,
            id,
            insecure,
            name: name.into(),
            organization_id,
            phase: phase.into(),
            retention_days,
            secret_access_key_secret_name: None,
            slug: slug.into(),
            tags,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}
