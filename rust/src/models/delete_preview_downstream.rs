// this file is @generated
use serde::{Deserialize, Serialize};

/// A downstream resource that will be affected by the delete.
/// Currently scoped to child tables for a schema preview; the shape is
/// generic so we can add pipelines / queries later without breaking the
/// contract.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct DeletePreviewDownstream {
    /// Optional hint surfaced next to the name (e.g. owner of the child
    /// table, next run time for a pipeline).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub detail: Option<String>,

    /// `trino_table` / `pipeline` — a short tag the UI switches on.
    pub kind: String,

    pub name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DeletePreviewDownstream {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(kind: impl Into<String>, name: impl Into<String>) -> Self {
        Self {
            detail: None,
            kind: kind.into(),
            name: name.into(),
            extra: serde_json::Map::new(),
        }
    }
}
