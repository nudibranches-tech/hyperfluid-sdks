// this file is @generated
use serde::{Deserialize, Serialize};

use super::ref_status::RefStatus;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct UpdateRefRequest {
    pub attempts: i64,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub error_message: Option<String>,

    pub key: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub labels: Option<Vec<String>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub locked_at: Option<chrono::DateTime<chrono::Utc>>,

    /// Lock-ownership guard: when set, the update only applies if the ref is
    /// still locked by this run. Protects against a run whose refs were
    /// reclaimed (dangling-lock janitor) clobbering the state written by the
    /// run that re-claimed them. When `None` the update is unconditional
    /// (console/manual actions).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub locked_by: Option<uuid::Uuid>,

    pub pipeline_checksum: String,

    pub pipeline_id: uuid::Uuid,

    pub status: RefStatus,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateRefRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        attempts: i64,
        key: impl Into<String>,
        pipeline_checksum: impl Into<String>,
        pipeline_id: uuid::Uuid,
        status: RefStatus,
    ) -> Self {
        Self {
            attempts,
            error_message: None,
            key: key.into(),
            labels: None,
            locked_at: None,
            locked_by: None,
            pipeline_checksum: pipeline_checksum.into(),
            pipeline_id,
            status,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `error_message`.
    #[must_use]
    pub fn error_message(mut self, error_message: impl Into<String>) -> Self {
        self.error_message = Some(error_message.into());
        self
    }

    /// Sets `labels`.
    #[must_use]
    pub fn labels(mut self, labels: impl Into<Vec<String>>) -> Self {
        self.labels = Some(labels.into());
        self
    }

    /// Sets `locked_at`.
    #[must_use]
    pub fn locked_at(mut self, locked_at: impl Into<chrono::DateTime<chrono::Utc>>) -> Self {
        self.locked_at = Some(locked_at.into());
        self
    }

    /// Sets `locked_by`.
    #[must_use]
    pub fn locked_by(mut self, locked_by: impl Into<uuid::Uuid>) -> Self {
        self.locked_by = Some(locked_by.into());
        self
    }
}
