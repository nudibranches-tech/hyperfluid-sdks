// this file is @generated
use serde::{Deserialize, Serialize};

use super::pipeline_detail_group::PipelineDetailGroup;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct PipelineDetailResponse {
    pub created_at: chrono::DateTime<chrono::Utc>,

    /// The destination prefix applied to all files written to the destination bucket.
    /// Used to construct the correct S3 browser path from a source-relative ref key.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub destination_prefix: Option<String>,

    pub groups: Vec<PipelineDetailGroup>,

    /// The harbor the pipeline belongs to; the pipeline runs in that harbor's
    /// namespace.
    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    pub name: String,

    /// Cron expression for scheduled pipelines, or "one_off" for one-time runs.
    pub schedule: String,

    pub status: bool,

    pub suspended: bool,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PipelineDetailResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        groups: Vec<PipelineDetailGroup>,
        harbor_id: uuid::Uuid,
        id: uuid::Uuid,
        name: impl Into<String>,
        schedule: impl Into<String>,
        status: bool,
        suspended: bool,
        r#type: impl Into<String>,
    ) -> Self {
        Self {
            created_at,
            destination_prefix: None,
            groups,
            harbor_id,
            id,
            name: name.into(),
            schedule: schedule.into(),
            status,
            suspended,
            r#type: r#type.into(),
            extra: serde_json::Map::new(),
        }
    }
}
