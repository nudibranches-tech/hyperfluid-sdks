// this file is @generated
use serde::{Deserialize, Serialize};

use super::backup_origin::BackupOrigin;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ManagedPostgresqlBackupResponse {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub backup_id: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub backup_name: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub cnpg_backup_name: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub conditions: Option<serde_json::Value>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub error: Option<String>,

    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    pub managed_postgresql_id: uuid::Uuid,

    pub method: String,

    pub name: String,

    pub organization_id: uuid::Uuid,

    pub origin: BackupOrigin,

    pub phase: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub scheduled_backup_name: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub size_bytes: Option<i64>,

    pub slug: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub started_at: Option<chrono::DateTime<chrono::Utc>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub stopped_at: Option<chrono::DateTime<chrono::Utc>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub target: Option<String>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ManagedPostgresqlBackupResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        harbor_id: uuid::Uuid,
        id: uuid::Uuid,
        managed_postgresql_id: uuid::Uuid,
        method: impl Into<String>,
        name: impl Into<String>,
        organization_id: uuid::Uuid,
        origin: BackupOrigin,
        phase: impl Into<String>,
        slug: impl Into<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            backup_id: None,
            backup_name: None,
            cnpg_backup_name: None,
            conditions: None,
            created_at,
            error: None,
            harbor_id,
            id,
            managed_postgresql_id,
            method: method.into(),
            name: name.into(),
            organization_id,
            origin,
            phase: phase.into(),
            scheduled_backup_name: None,
            size_bytes: None,
            slug: slug.into(),
            started_at: None,
            stopped_at: None,
            target: None,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}
