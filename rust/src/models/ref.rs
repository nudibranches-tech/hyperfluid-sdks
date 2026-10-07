// this file is @generated
use serde::{Deserialize, Serialize};

use super::ref_status::RefStatus;

/// A reference to a file in a storage bucket
/// This reference is created upon scanning a bucket and is used to track the
/// status of the file through the pipeline.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct Ref {
    pub attempts: i64,

    pub created_at: chrono::DateTime<chrono::Utc>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub error_message: Option<String>,

    pub key: String,

    /// ARN-style metadata accumulated per step for this ref. Append-only.
    /// Format `hf:pipelines:{kind}[:{qualifier}]::{value}` — see
    /// `crate::models::labels` for builders. Used by retriable steps to skip
    /// already-completed work and by routing steps to record produced paths.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub labels: Option<Vec<String>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub locked_at: Option<chrono::DateTime<chrono::Utc>>,

    /// The ID of the pipeline run that locked the reference
    /// This is used to track the progress of the pipeline run
    /// If the pipeline run is unhealthy (missed a heartbeat), the reference
    /// will be unlocked and the pipeline run will be considered failed.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub locked_by: Option<uuid::Uuid>,

    pub pipeline_checksum: String,

    pub pipeline_id: uuid::Uuid,

    pub status: RefStatus,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Ref {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        attempts: i64,
        created_at: chrono::DateTime<chrono::Utc>,
        key: impl Into<String>,
        pipeline_checksum: impl Into<String>,
        pipeline_id: uuid::Uuid,
        status: RefStatus,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            attempts,
            created_at,
            error_message: None,
            key: key.into(),
            labels: None,
            locked_at: None,
            locked_by: None,
            pipeline_checksum: pipeline_checksum.into(),
            pipeline_id,
            status,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}
