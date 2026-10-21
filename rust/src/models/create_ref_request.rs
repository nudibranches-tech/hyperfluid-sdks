// this file is @generated
use serde::{Deserialize, Serialize};

use super::ref_status::RefStatus;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateRefRequest {
    pub key: String,

    pub pipeline_checksum: String,

    pub pipeline_id: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub status: Option<RefStatus>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateRefRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        key: impl Into<String>,
        pipeline_checksum: impl Into<String>,
        pipeline_id: uuid::Uuid,
    ) -> Self {
        Self {
            key: key.into(),
            pipeline_checksum: pipeline_checksum.into(),
            pipeline_id,
            status: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `status`.
    #[must_use]
    pub fn status(mut self, status: impl Into<RefStatus>) -> Self {
        self.status = Some(status.into());
        self
    }
}
