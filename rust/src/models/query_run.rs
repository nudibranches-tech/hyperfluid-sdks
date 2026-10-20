// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    query_result::QueryResult, query_run_error::QueryRunError, query_run_status::QueryRunStatus,
};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct QueryRun {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub error: Option<QueryRunError>,

    pub query_id: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub result: Option<QueryResult>,

    pub status: QueryRunStatus,

    /// The timeout the run executes with, in seconds. Absent when this
    /// console instance no longer tracks the run.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub timeout_seconds: Option<i64>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl QueryRun {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(query_id: uuid::Uuid, status: QueryRunStatus) -> Self {
        Self {
            error: None,
            query_id,
            result: None,
            status,
            timeout_seconds: None,
            extra: serde_json::Map::new(),
        }
    }
}
