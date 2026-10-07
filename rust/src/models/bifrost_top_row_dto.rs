// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct BifrostTopRowDto {
    /// The dimension's key. For `dimension=table`/`tier`, a blank/"unclassified"
    /// key means the underlying events had no captured `table` (raw-SQL paths
    /// — ADR-0022 non-goal, no SQL parser yet).
    pub key: String,

    pub queries: i64,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub rows: Option<i64>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BifrostTopRowDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(key: impl Into<String>, queries: i64) -> Self {
        Self {
            key: key.into(),
            queries,
            rows: None,
            extra: serde_json::Map::new(),
        }
    }
}
