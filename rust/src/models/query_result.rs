// this file is @generated
use serde::{Deserialize, Serialize};

use super::query_result_column::QueryResultColumn;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct QueryResult {
    pub columns: Vec<QueryResultColumn>,

    pub execution_time_ms: i64,

    pub has_more: bool,

    pub query_id: uuid::Uuid,

    pub rows: Vec<Vec<serde_json::Value>>,

    pub total_rows: i64,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub trino_query_id: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl QueryResult {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        columns: Vec<QueryResultColumn>,
        execution_time_ms: i64,
        has_more: bool,
        query_id: uuid::Uuid,
        rows: Vec<Vec<serde_json::Value>>,
        total_rows: i64,
    ) -> Self {
        Self {
            columns,
            execution_time_ms,
            has_more,
            query_id,
            rows,
            total_rows,
            trino_query_id: None,
            extra: serde_json::Map::new(),
        }
    }
}
