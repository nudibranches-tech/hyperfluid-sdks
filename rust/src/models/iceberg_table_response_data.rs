// this file is @generated
use serde::{Deserialize, Serialize};

use super::{crd_status_snapshot::CrdStatusSnapshot, resource_source::ResourceSource};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct IcebergTableResponseData {
    /// Metadata annotations copied from the CRD when `source = Crd`. The UI
    /// surfaces well-known keys (e.g. `hyperfluid.nudibranches.tech/source`,
    /// `hyperfluid.nudibranches.tech/pipeline`) as coloured badges.
    pub annotations: std::collections::HashMap<String, String>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub creator_id: uuid::Uuid,

    pub data_container_id: uuid::Uuid,

    pub ddl_statement: String,

    pub id: uuid::Uuid,

    pub medallion_tier: String,

    pub schema_id: uuid::Uuid,

    pub schema_name: String,

    pub source: ResourceSource,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub status: Option<CrdStatusSnapshot>,

    pub table_name: String,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl IcebergTableResponseData {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        annotations: std::collections::HashMap<String, String>,
        created_at: chrono::DateTime<chrono::Utc>,
        creator_id: uuid::Uuid,
        data_container_id: uuid::Uuid,
        ddl_statement: impl Into<String>,
        id: uuid::Uuid,
        medallion_tier: impl Into<String>,
        schema_id: uuid::Uuid,
        schema_name: impl Into<String>,
        source: ResourceSource,
        table_name: impl Into<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            annotations,
            created_at,
            creator_id,
            data_container_id,
            ddl_statement: ddl_statement.into(),
            id,
            medallion_tier: medallion_tier.into(),
            schema_id,
            schema_name: schema_name.into(),
            source,
            status: None,
            table_name: table_name.into(),
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}
