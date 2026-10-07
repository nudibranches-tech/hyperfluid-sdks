// this file is @generated
use serde::{Deserialize, Serialize};

use super::resource_origin::ResourceOrigin;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ManagedPostgresqlResponse {
    /// How long this database may go without shipping a WAL segment, in
    /// seconds — its worst-case recovery point objective while idle.
    ///
    /// This is the value the running cluster is configured with, not the one
    /// its spec asks for, so it bounds a point-in-time restore picker on a fact
    /// rather than on an assumption. `0` means no forced segment switch, so
    /// nothing bounds the lag on an idle database; `null` means the platform
    /// has nothing to say — the database archives nowhere, or the operator has
    /// not reported on it yet.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub archive_interval_seconds: Option<i32>,

    pub backup_policy: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub backup_schedule: Option<String>,

    pub backup_schedule_suspend: bool,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub backup_schedule_target: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub conditions: Option<serde_json::Value>,

    pub configuration: String,

    pub created_at: chrono::DateTime<chrono::Utc>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub current_primary: Option<String>,

    pub database_name: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    pub engine: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub external_endpoint: Option<String>,

    /// What barman says can actually be restored. All three are `null` on a
    /// database that archives nowhere; `first_recoverability_point` and
    /// `last_successful_backup_time` are both `null` on one that archives WAL
    /// and has never had a base backup — which is not restorable, however
    /// healthy its archiver looks.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub first_recoverability_point: Option<chrono::DateTime<chrono::Utc>>,

    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    pub instances: i32,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub last_failed_backup_time: Option<chrono::DateTime<chrono::Utc>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub last_successful_backup_time: Option<chrono::DateTime<chrono::Utc>>,

    pub name: String,

    pub node_tier: String,

    pub organization_id: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub phase: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub read_endpoint: Option<String>,

    pub ready_instances: i32,

    pub slug: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub source: Option<ResourceOrigin>,

    pub storage_size: String,

    pub tags: Vec<String>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    pub version: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub write_endpoint: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ManagedPostgresqlResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        backup_policy: impl Into<String>,
        backup_schedule_suspend: bool,
        configuration: impl Into<String>,
        created_at: chrono::DateTime<chrono::Utc>,
        database_name: impl Into<String>,
        engine: impl Into<String>,
        harbor_id: uuid::Uuid,
        id: uuid::Uuid,
        instances: i32,
        name: impl Into<String>,
        node_tier: impl Into<String>,
        organization_id: uuid::Uuid,
        ready_instances: i32,
        slug: impl Into<String>,
        storage_size: impl Into<String>,
        tags: Vec<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
        version: impl Into<String>,
    ) -> Self {
        Self {
            archive_interval_seconds: None,
            backup_policy: backup_policy.into(),
            backup_schedule: None,
            backup_schedule_suspend,
            backup_schedule_target: None,
            conditions: None,
            configuration: configuration.into(),
            created_at,
            current_primary: None,
            database_name: database_name.into(),
            description: None,
            engine: engine.into(),
            external_endpoint: None,
            first_recoverability_point: None,
            harbor_id,
            id,
            instances,
            last_failed_backup_time: None,
            last_successful_backup_time: None,
            name: name.into(),
            node_tier: node_tier.into(),
            organization_id,
            phase: None,
            read_endpoint: None,
            ready_instances,
            slug: slug.into(),
            source: None,
            storage_size: storage_size.into(),
            tags,
            updated_at,
            version: version.into(),
            write_endpoint: None,
            extra: serde_json::Map::new(),
        }
    }
}
