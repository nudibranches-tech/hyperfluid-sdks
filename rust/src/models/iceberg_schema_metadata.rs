// this file is @generated
use serde::{Deserialize, Serialize};

use super::{crd_status_snapshot::CrdStatusSnapshot, resource_source::ResourceSource};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct IcebergSchemaMetadata {
    /// Annotations mirrored from the `TrinoSchema` CRD metadata when
    /// `source = Crd`. Empty otherwise.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub annotations: Option<std::collections::HashMap<String, String>>,

    pub cdc_enabled: bool,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub creator_id: uuid::Uuid,

    pub data_container_id: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    pub id: uuid::Uuid,

    pub location: String,

    pub medallion_tier: String,

    pub schema_name: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub source: Option<ResourceSource>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub status: Option<CrdStatusSnapshot>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl IcebergSchemaMetadata {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        cdc_enabled: bool,
        created_at: chrono::DateTime<chrono::Utc>,
        creator_id: uuid::Uuid,
        data_container_id: uuid::Uuid,
        id: uuid::Uuid,
        location: impl Into<String>,
        medallion_tier: impl Into<String>,
        schema_name: impl Into<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            annotations: None,
            cdc_enabled,
            created_at,
            creator_id,
            data_container_id,
            description: None,
            id,
            location: location.into(),
            medallion_tier: medallion_tier.into(),
            schema_name: schema_name.into(),
            source: None,
            status: None,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}
