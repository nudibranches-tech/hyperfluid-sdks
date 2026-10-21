// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct ExecuteRequest {
    pub data_dock_id: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub limit: Option<i64>,

    /// Id for the run's history entry, chosen by the caller so it can cancel
    /// the run while it executes. Generated server-side when absent.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub query_id: Option<uuid::Uuid>,

    pub sql: String,

    /// Seconds before the statement is cancelled. Must sit inside the range
    /// `GET /api/v1/harbors/{harbor_id}/tiny-query/limits` returns; omitted,
    /// the server default applies.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub timeout_seconds: Option<i64>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ExecuteRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data_dock_id: uuid::Uuid, sql: impl Into<String>) -> Self {
        Self {
            data_dock_id,
            limit: None,
            query_id: None,
            sql: sql.into(),
            timeout_seconds: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `limit`.
    #[must_use]
    pub fn limit(mut self, limit: impl Into<i64>) -> Self {
        self.limit = Some(limit.into());
        self
    }

    /// Sets `query_id`.
    #[must_use]
    pub fn query_id(mut self, query_id: impl Into<uuid::Uuid>) -> Self {
        self.query_id = Some(query_id.into());
        self
    }

    /// Sets `timeout_seconds`.
    #[must_use]
    pub fn timeout_seconds(mut self, timeout_seconds: impl Into<i64>) -> Self {
        self.timeout_seconds = Some(timeout_seconds.into());
        self
    }
}
