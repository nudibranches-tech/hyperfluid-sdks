// this file is @generated
use serde::{Deserialize, Serialize};

use super::workload_kind::WorkloadKind;

/// A `(namespace, kind, name)` identity for cross-referencing a workload
/// without repeating its whole row.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct WorkloadRef {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub harbor_id: Option<uuid::Uuid>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub harbor_slug: Option<String>,

    pub kind: WorkloadKind,

    pub name: String,

    pub namespace: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub organization_id: Option<uuid::Uuid>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl WorkloadRef {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(kind: WorkloadKind, name: impl Into<String>, namespace: impl Into<String>) -> Self {
        Self {
            harbor_id: None,
            harbor_slug: None,
            kind,
            name: name.into(),
            namespace: namespace.into(),
            organization_id: None,
            extra: serde_json::Map::new(),
        }
    }
}
