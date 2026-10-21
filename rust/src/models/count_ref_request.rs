// this file is @generated
use serde::{Deserialize, Serialize};

use super::ref_status::RefStatus;

#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct CountRefRequest {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub key: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub locked: Option<bool>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub pipeline_id: Option<uuid::Uuid>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub status: Option<RefStatus>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub updated_at_after: Option<chrono::DateTime<chrono::Utc>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub updated_at_before: Option<chrono::DateTime<chrono::Utc>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CountRefRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            key: None,
            locked: None,
            pipeline_id: None,
            status: None,
            updated_at_after: None,
            updated_at_before: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `key`.
    #[must_use]
    pub fn key(mut self, key: impl Into<String>) -> Self {
        self.key = Some(key.into());
        self
    }

    /// Sets `locked`.
    #[must_use]
    pub fn locked(mut self, locked: impl Into<bool>) -> Self {
        self.locked = Some(locked.into());
        self
    }

    /// Sets `pipeline_id`.
    #[must_use]
    pub fn pipeline_id(mut self, pipeline_id: impl Into<uuid::Uuid>) -> Self {
        self.pipeline_id = Some(pipeline_id.into());
        self
    }

    /// Sets `status`.
    #[must_use]
    pub fn status(mut self, status: impl Into<RefStatus>) -> Self {
        self.status = Some(status.into());
        self
    }

    /// Sets `updated_at_after`.
    #[must_use]
    pub fn updated_at_after(
        mut self,
        updated_at_after: impl Into<chrono::DateTime<chrono::Utc>>,
    ) -> Self {
        self.updated_at_after = Some(updated_at_after.into());
        self
    }

    /// Sets `updated_at_before`.
    #[must_use]
    pub fn updated_at_before(
        mut self,
        updated_at_before: impl Into<chrono::DateTime<chrono::Utc>>,
    ) -> Self {
        self.updated_at_before = Some(updated_at_before.into());
        self
    }
}
