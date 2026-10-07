// this file is @generated
use serde::{Deserialize, Serialize};

use super::compute_dock_partition_status::ComputeDockPartitionStatus;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ComputeDockResponse {
    pub created_at: chrono::DateTime<chrono::Utc>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    pub enabled: bool,

    pub engine: String,

    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    pub name: String,

    pub organization_id: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub partitions: Option<Vec<ComputeDockPartitionStatus>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub phase: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub rest_endpoint: Option<String>,

    pub slug: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub ssh_endpoint: Option<String>,

    pub tags: Vec<String>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ComputeDockResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        enabled: bool,
        engine: impl Into<String>,
        harbor_id: uuid::Uuid,
        id: uuid::Uuid,
        name: impl Into<String>,
        organization_id: uuid::Uuid,
        slug: impl Into<String>,
        tags: Vec<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            created_at,
            description: None,
            enabled,
            engine: engine.into(),
            harbor_id,
            id,
            name: name.into(),
            organization_id,
            partitions: None,
            phase: None,
            rest_endpoint: None,
            slug: slug.into(),
            ssh_endpoint: None,
            tags,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}
